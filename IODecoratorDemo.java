package Main;
import java.io.*;

class LowerCaseReader extends FilterReader {

    protected LowerCaseReader(Reader in) {
        super(in);
    }

    @Override
    public int read() throws IOException {
        int ch = super.read();

        if (ch == -1) {
            return -1;
        }

        return Character.toLowerCase((char) ch);
    }

    @Override
    public int read(char[] buffer, int offset, int length)
            throws IOException {

        int count = super.read(buffer, offset, length);

        if (count == -1) {
            return -1;
        }

        for (int i = offset; i < offset + count; i++) {
            buffer[i] = Character.toLowerCase(buffer[i]);
        }

        return count;
    }
}

public class IODecoratorDemo{

    public static void main(String[] args) {

        String text = "HELLO JAVA DESIGN PATTERN";

        try (Reader reader =
                     new LowerCaseReader(new StringReader(text))) {

            int ch;

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            System.out.println();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}