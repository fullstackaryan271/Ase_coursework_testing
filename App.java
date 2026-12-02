/**
 * University of Leeds, School of Computer Sciences 2026
 */
import javax.swing.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.HashMap;

public class App{
    public static void main(String[] args){
        try{
            final GameProps props = parse();
            runGame(props);
        }catch(Exception e){
            e.printStackTrace();
            System.exit(0);
        }
    }

    public static void runGame(final GameProps props){
        System.out.println(props);

        JFrame frame = new JFrame("My game");
        frame.setSize(props.getFrameSize());
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FlappyBird bird = new FlappyBird(props);
        frame.add(bird);
        bird.requestFocus();
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * reader for  the set-up file
     * @return GameProps object
     * @throws IOException
     */
    public static GameProps parse() throws IOException{
        final String fileName = "GameSetUp.txt";
        final Set<String> keyWords = Set.of("frameWidth", "frameHeight", "birdWidth", "birdHeight", "gravity", "pipesInterval", "frameRate", "userBoost");
        final Set<String> doubleValues = Set.of("pipesInterval");

        Stream<String> stream = Files.lines(Paths.get(fileName));
        List<String[]> lines = stream.map(l -> l.split(","))
                                .filter(l -> l.length==2)
                                .filter(l -> keyWords.contains(l[0]))
                                .collect(Collectors.toList());
        stream.close();

        if(lines.size() != keyWords.size())
            throw new IOException("Set-up has wrong number of parameters!");

        HashMap<String, Number> props = new HashMap<String, Number>();
        for(String[] line: lines){
            if(props.get(line[0])!=null)
                throw new IOException("Set-up has duplicate of parameters!");

            Number tmp;
            if(doubleValues.contains(line[0]))
                tmp = Double.parseDouble(line[1].replaceAll("\\s",""));
            else
                tmp = Integer.parseInt(line[1].replaceAll("\\s",""));

            if(tmp.doubleValue() >0)
                props.put(line[0], tmp);
            else
                throw new IOException("Property must be greater than zero");
        }

        // test correct keywords
        if(!props.keySet().equals(keyWords))
            throw new IOException("incorrect or missing keywords in setup file.");

        return new GameProps(props.get("frameWidth").intValue(),
                            props.get("frameHeight").intValue(),
                            props.get("birdWidth").intValue(),
                            props.get("birdHeight").intValue(),
                            props.get("gravity").intValue(),
                            props.get("userBoost").intValue(),
                            props.get("pipesInterval").doubleValue(),
                            props.get("frameRate").intValue());
    }
}
