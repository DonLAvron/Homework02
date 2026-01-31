//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

System.out.println("Задача 1");
var dog = 8.0;
var cat = 3.6;
var paper = 763789;
System.out.println("dog = " + dog);
System.out.println("cat = " + cat);
System.out.println("paper = " + paper + "\n");

System.out.println("Задача 2");
dog = dog + 4;
cat = cat + 4;
paper = paper + 4;
System.out.println("dog2 = " + dog);
System.out.println("cat2 = " + cat);
System.out.println("paper2 = " + paper + "\n");

System.out.println("Задача 3");
dog = dog - 3.5;
cat = cat - 1.6;
paper = paper - 7639;
System.out.println("dog3 = " + dog);
System.out.println("cat3 = " + cat);
System.out.println("paper3 = "+ paper + "\n");

System.out.println("Задача 4");
var friend = 19;
System.out.println("friend = " + friend);
friend = friend + 2;
System.out.println("friend2 = " + friend);
friend = friend / 7;
System.out.println("friend3 = " + friend + "\n");

System.out.println("Задача 5");
var frog = 3.5;
System.out.println("frog = " + frog);
frog = frog * 10;
System.out.println("frog2 = " + frog);
frog = frog / 3.5;
System.out.println("frog3 = " + frog);
frog = frog + 4;
System.out.println("frog4 = " + frog + "\n");

System.out.println("Задача 6");
var weightOneBoxer = 78.2;
var weightTwoBoxer= 82.7;
var weightTotal = weightOneBoxer + weightTwoBoxer;
System.out.println("Масса одного боксера = " + weightOneBoxer + "кг!");
System.out.println("Масса второго боксера = " + weightTwoBoxer + "кг!");
System.out.println("Общая масса двух бойцов = " + weightTotal + "кг!");
var differenceWeight = weightTwoBoxer - weightOneBoxer;
System.out.println("Разница между массами бойцов = " +
        differenceWeight + "кг!" + "\n");

System.out.println("Задача 7");
var remainderOfTheDivision = weightTwoBoxer % weightOneBoxer;
System.out.println("Разница между двумя весами, с помощью операции (остаток от деления) = " +
        remainderOfTheDivision + "кг!" + "\n");

System.out.println("Задача 8");
var totalHours = 640;
System.out.println("Всего часов работы = " + totalHours);
var hoursPerWorker = 8;
System.out.println("Часов работы на одного работника = " + hoursPerWorker);
var totalWorkers = totalHours / hoursPerWorker;
System.out.println("Всего работников в компании - " +
        totalWorkers + " человек");
totalWorkers = totalWorkers + 94;
totalHours = totalWorkers * hoursPerWorker;
System.out.println("Если в компании работает " +
        totalWorkers + " человека, то всего " +
        totalHours +" часов работы может быть поделено между сотрудниками" +
        "\n");
    }
}