import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.HashMap;

public class Demo4 {
    //创建计数双列集合
    static HashMap<String,Integer> hm = new HashMap<>();
    public static void main(String[] args) throws IOException {
        //文件类综合练习
        //综合练习一： 在当前模块下的aaa文件夹中创建一个a.txt文件
        System.out.println("=======综合练习一=======");
        //创建一个文件对象
        File file1 = new File("aaa//a.txt");
        //调用createNewFile（）方法在目标路径下创建文件 并打印结果
        System.out.println(file1.createNewFile() ? "创建成功" : "创建失败");

        //综合练习二：定义一个方法找到某文件夹中是否存在以avi结尾的电影
        System.out.println("=======综合练习二=======");
        //创建一个文件对象
        File file2 = new File("aaa");
        File[] files1 = haveAvi(file2);
        //查看查找结果
        //判断：1）路径是否不存在 2）是否查找得到
        //遍历结果并打印
        if (files1 == null || files1.length == 0) {
            System.out.println(file2.getName() + "中不存在以avi结尾的电影");
        }else {
            for (File file : files1) {
                System.out.println(file.getName());
            }
        }

        //综合练习三：找到电脑中所有以avi结尾的电影
        /*System.out.println("=======综合练习三=======");
        //调用静态方法获取所有盘符
        File[] files3 = File.listRoots();
        //遍历盘符数组
        for (File file3 : files3) {
            //调用方法查询
            File[] files4 = findAvi(file3);
            // 判断 1）路径是否不存在 2）是否为空数组
            // 遍历查询结果并打印
            if (files4 == null || files4.length == 0) {
                System.out.println(file3 + "中不存在以avi结尾的电影");
            }else {
                for (File file4 : files4) {
                    System.out.println(file4.getName());
                }
            }
        }*/


        //综合练习四：删除一个多级文件夹
        System.out.println("=======综合练习四=======");
        File file5 = new File("D://创建文件夹练习");
        //调用方法删除文件（夹）
        deleteDirctory(file5);
        //打印文件（夹）是否存在以验证删除结果
        System.out.println(file5.exists());


        //综合练习五：统计一个文件(夹)的总大小
        System.out.println("======综合练习五======");
        System.out.println(getDirctoryLength(new File("D://疯子"))/1024/1024/1024.0 + " GB");


        //综合练习六：统计一个文件夹中每种文件的个数
        System.out.println("=====综合练习六=====");
        //遍历文件夹  + 双列集合计数
        acountFile(new File("D://疯子"));
        System.out.println(hm);





    }


    //统计文件夹的大小
    public static long getDirctoryLength(File file) {
        long length = 0;
        if (file.isFile()) {
            length = file.length();
        }else {
            File[] files = file.listFiles();
            for (File file1 : files) {
                length += getDirctoryLength(file1);
            }
        }
        return length;
    }

    //计算文件夹中各种文件的个数
    private static void acountFile(File file) {
        //判断 是文件还是文件夹
        if (file.isFile()) {
            //是文件则 获取后缀 并计数
            //获取扩展名
            String[] str = file.getName().split("\\.");
            String name;
            if (str.length >= 2) {
                name = str[str.length - 1];
            }else {
                name = "未知";
            }
            //计数
            //判断该扩展名是否已经得到过
            if (hm.containsKey(name)) {
                //扩展名已遍历过 则获取已记录数量 再加一
                Integer cnt = hm.get(name);
                cnt++;
                hm.put(name,cnt);
            }else {
                //扩展名不存在 则数量直接记录为1
                hm.put(name,1);
            }
            
        }else {
            //如果为文件夹 则遍历该文件夹并对每一个内容重复调用此方法
            File[] files1 = file.listFiles();
            for (File file1 : files1) {
                acountFile(file1);
            }
        }
    }

    //查询目标文件夹中以avi结尾的电影
    public static File[] haveAvi(File dirctory) {
        File[] files = dirctory.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                //判断  如果遇到文件夹 再次调用本方法 利用递归实现查询多级文件夹
                if (pathname.isDirectory()) {
                    haveAvi(pathname);
                }
                return pathname.getName().endsWith("avi");
            }
        });
        return files;
    }

    //删除文件夹
    public static void deleteDirctory(File dirctory) {
        //判断 1）尝试直接删除
        //    2）若删除失败（非空文件夹）则遍历该文件夹 遍历结果数组并重复调用本方法删除它的子目录
        //      最后再次尝试删除文件夹
        dirctory.delete();
        if (dirctory.exists()) {
            //删除后还存在说明删除失败 即为非空文件夹 所有要清空文件夹
            File[] files = dirctory.listFiles();
            for (File file : files) {
                deleteDirctory(file);
            }
            //把清空后的文件夹删去
            dirctory.delete();
        }

    }


}
