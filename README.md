# TyQuiz
English to Sanskrit Quiz  ---- TySanskritQuiz.jar --- java archive resource

Just a simple program to test you're Sanskrit and Devangari skills.  I just made it for fun and to (re)learn how to use Java.
It's far from the be all and end all of computer programming or learning languages. To me Java is a simple fun language that reminds me of when I first learnt BASIC and PASCAL.
Hope it's of some use to someone oneday.  

Ty

----------------------------------------------------------------------------------
Some Demo videos:

https://www.youtube.com/watch?v=k7UM0Oh9QYw

https://www.youtube.com/watch?v=Br1AmjUhktM

https://www.youtube.com/watch?v=xQ9ZgxMiVVk

https://www.youtube.com/watch?v=oqzGgKWER8w

https://www.youtube.com/watch?v=toN-KtaORIs

---------------------------------------------
Java is a computer programming language.  What's clever is the code is the same for every platform:
windows, linux etc.  A virtual microprocessor Java Runtimes can be installed on each platform.
makes a lot of sense if you don't need to target specific 'bells and whistles' on the latest cpu's.

It does mean you may to check if you have Java installed by opening a terminal window and type

java --version

and then to run the program:
java -jar TySanskritQuiz.jar

I've compiled the files using version XX so if you version is older it will not run.
You could upgrade to the latest java runtimes or you can download all the files and follow the 
compile instructions below.

---------------------------------------------
Linux
Min version of java to compile and run.

Check you're version of javac and java

java -v

javac -v


To compile:
javac TyQuiz.class TyDB.class TyGetRandomNumbers.java

To Run:
java TyQuiz

You may need to upgrade your versions if you get an error.


----------------------
Mac
I have not done any testing as yet.
check if you've got java already installed:
bash
java -v

if no (and provided you've got brew installed brew -v)
bash
brew install openjdk


---------------------------
Windows

The pc wouldn't compile so I had to update java

download

microsoft-jdk-25.0.5.1-windows-x64.msi

double click to install and then

PS C:\ty\TyQuiz1> java -version
openjdk version "25.0.5.1" 2026-11-17 LTS
OpenJDK Runtime Environment Microsoft-16142610 (build 25.0.5.1+2-LTS)
OpenJDK 64-Bit Server VM Microsoft-16142610 (build 25.0.5.1+2-LTS, mixed mode, sharing)
PS C:\ty\TyQuiz1>

from there I was able to compile and run




If you are using Windows Power shell you'll need to enable UTF8 to display Devangari. The following command will
enable UTF8 to display Devangari else the characters will appear as ??????

[Console]::OutputEncoding = [System.Text.Encoding]::UTF8

[Console]::InputEncoding  = [System.Text.Encoding]::UTF8

$OutputEncoding = [System.Text.Encoding]::UTF8

-------------------------------------------------------------------------
Android:
Android is (was) built on Java although there's no mechanism to run jar file.  You can
download a free app Javadroid from the Playstore.  

https://play.google.com/store/apps/details?id=ru.iiec.jvdroid


------------------------------------------------------------------------------------
Iphone:
I don't know - perhaps not as Objective C is the preferred language.
Found this but don't have an Iphone
https://apps.apple.com/us/app/jedona-compiler-for-java/id1160423626



