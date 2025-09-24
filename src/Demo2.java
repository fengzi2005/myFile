import java.io.File;
import java.io.IOException;

public class Demo2 {
    public static void main(String[] args) throws IOException {
        //File的常见成员方法
        //创建与删除

        //1.创建文件
        System.out.println("======创建文件======");
        //createNewFile() 返回值为boolean
        //创建成功返回true 失败返回false 该文件已存在
        //若父级路径不存在则抛出异常
        File file1 = new File("D://创建练习.txt");
        System.out.println(file1.createNewFile());

        //2.创建文件夹
        System.out.println("======创建文件夹======");

        //mkdir() 创建单级文件夹
        //返回boolean值 创建成功返回true 失败返回false （路径中有重名的文件或者文件夹）
        //只能创建单级文件夹 写多级前面的都当作父级路径 父级路径不存在同样返回false
        File file2 = new File("创建文件夹练习");
        System.out.println(file2.mkdir());

        //mkdirs() 创建多级文件夹 也可单级 常用**
        //返回值与mkdir（）一样
        File file3 = new File("D://创建文件夹练习//创建//再创建");
        System.out.println(file3.mkdirs());


        //删除文件或文件夹
        System.out.println("======删除文件or文件夹======");
        ////delete()  删除文件 返回值是boolean 且不走回收站 直接删除
        //删除文件夹
        //若文件夹为空则能删除 不为空则删除失败返回false
        //删除空文件
        System.out.println(file1.delete());
        //删除空文件夹
        System.out.println(file2.delete());
        //删除不存在的文件（夹） 返回false
        System.out.println(new File("D://风").delete());
        //删除非空文件夹
        System.out.println(new File("D://创建文件夹练习").delete());


    }
}
