import java.io.*;
class File{
public static void main(String [] args) throws IOException
{
FileReader f = new FileReader ("test.txt");
int c;
while((c=f.read())!=-1)
{
System.out.println((char)c);
}
f.close();
}
}