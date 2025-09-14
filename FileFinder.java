import java.io.File;

class FileFinder {


    public static void main(String[] args) {
        FileFinder f = new FileFinder();
        File root = new File("C:\\Users\\CodeLine\\code_creators_git\\From_Mulk");
        String name = "Front3.txt";
        System.out.println(f.findFileByName(root, name));
    }

    public File findFileByName(File rootDir, String fileName) {
        if (!rootDir.isDirectory()) {
            return null;
        }
        File[] files = rootDir.listFiles();
        for (File file : files) {
            if (file.isFile() && file.getName().equalsIgnoreCase(fileName)) {
                return file;
            }
            if (file.isDirectory()) {
                return findFileByName(file, fileName);

            }

        }
        return null;
    }
}



