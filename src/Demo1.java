import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.regex.Pattern;

public class Demo1 {
    //File 常见成员方法
    //1.判断
    //isFile() 判断是否为文件
    //isDirectory() 判断是否为文件夹
    //exists() 判断文件是否存在
    public static void main(String[] args) {
        System.out.println("=====存在的文件=====");
        File file1 = new File("D:\\媒体管理系统.txt");
        System.out.println(file1.isFile());
        System.out.println(file1.isDirectory());
        System.out.println(file1.exists());

        System.out.println("=====存在的文件夹=====");
        File file2 = new File("D:\\图吧");
        System.out.println(file2.isFile());
        System.out.println(file2.isDirectory());
        System.out.println(file2.exists());

        System.out.println("=====不存在的文件=====");
        File file3 = new File("D:\\子");
        System.out.println(file3.isFile());
        System.out.println(file3.isDirectory());
        System.out.println(file3.exists());



        //2.获取
        //length() 获取文件的大小 单位是字节 /1024得KB 再/1024得MB 再/1024得GB
        System.out.println("====获取文件大小====");
        System.out.println(file1.length());
        //特别的* 此方法不能用来获取文件夹得大小 一般返回0 就算返回了非零也不是文件夹的大小
        System.out.println(file2.length());

        //getAbsoluteFile() 获取绝对路径
        System.out.println("====获取绝对路径====");
        System.out.println(file1.getAbsoluteFile());

        //getPath() 获取定义时的路径
        System.out.println("====获取定义时的路径====");
        System.out.println(file1.getPath());

        //getName() 获取文件名 文件返回文件名＋扩展名 文件夹返回文件夹名
        System.out.println("====获取文件名====");
        System.out.println(file1.getName());

        //lastModified() 获取最后修改时间
        System.out.println("====获取最后修改时间====");
        //System.out.println(file1.lastModified());
        long time = file1.lastModified();
        //利用时间类转化为可视日期
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault());
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy年MM月dd日HH时mm分ss秒 EE a");
        String str = dtf.format(localDateTime);
        System.out.println(str);


    }
}
