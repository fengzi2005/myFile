import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;

public class Demo3 {
    public static void main(String[] args) {
        //遍历文件夹
        //调用File成员方法listFiles() ****常用
        // 1）当目标文件夹不存在 或者 目标不是文件夹时 返回null
        // 2）如果时空文件夹 则返回空数组
        /* 3）如果为非空文件夹 则会将该目录下所有文件与文件夹的路径以数组形式返回
                包括隐藏的文件及文件夹 */
        // 4）特别的  如果没有权限访问该文件夹则返回null
        File file1 = new File("D://遍历练习");
        //不过滤遍历
        System.out.println("====不过滤遍历====");
        File[] files1 = file1.listFiles();
        for (File file : files1) {
            System.out.println(file);
        }
        //过滤出txt 调用带参的listFiles（）方法
        System.out.println("=====过滤遍历=====");
        File[] files2 = file1.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return pathname.isFile() && pathname.getName().endsWith(".txt");
            }
        });
        for (File file : files2) {
            System.out.println(file);
        }

        //listFiles()另外一个参数不同的遍历
        File[] files3 = file1.listFiles(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                System.out.println();
                System.out.println("======");
                System.out.print(dir);
                System.out.print(name);
                return new File(dir, name).isFile();
            }
        });
        System.out.println();
        System.out.println("==========");
        for (File file : files3) {
            System.out.println(file);
        }


        //不常用遍历
        System.out.println("======list遍历======");

        // list（）方法
        //空参直接返回储存着文件名或文件夹的数组 且是String类型
        String[] list1 = file1.list();
        for (String s : list1) {
            System.out.println(s);
        }
        //与listFiles相似的一种带参方法重载 但是返回的文件（夹）名数组 而且是String类型
        System.out.println("===========");
        String[] list2 = file1.list(new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return new File(dir, name).isDirectory();
            }
        });
        for (String s : list2) {
            System.out.println(s);
        }



        //**File类静态方法 listRoots() 获取所有盘符 在全设备查找时使用到
        //返回一个File数组
        System.out.println("======获取所有盘符======");
        File[] files4 = File.listRoots();
        for (File file : files4) {
            System.out.println(file);
        }

    }




}
