//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
var dog = 8.0;
var cat = 3.6;
var paper = 763789;
System.out.println(dog);
System.out.println(cat);
System.out.println(paper);

System.out.println(dog = dog + 4);
System.out.println(cat = cat + 4);
System.out.println(paper = paper + 4);

System.out.println(dog = dog - 3.5);
System.out.println(cat = cat - 1.6);
System.out.println(paper = paper - 7639);

var friend = 19;
System.out.println(friend);
System.out.println(friend = friend + 2);
System.out.println(friend = friend / 7);

var frog = 3.5;
System.out.println(frog);
System.out.println(frog = frog * 10);
System.out.println(frog = frog / 3.5);
System.out.println(frog = frog + 4);

var boxerWeight1 = 78.2;
var boxerWright2 = 82.7;
var result = boxerWeight1 + boxerWright2;
System.out.println("Общая масса двух бойцов = " + result + "кг!");
var differenceWeight = boxerWright2 - boxerWeight1;
System.out.println("Разница между массами бойцов = " + differenceWeight + "кг!");

var remainderOfTheDivision = boxerWright2 % boxerWeight1;
System.out.println("Остаток от деления между двумя весами = " + remainderOfTheDivision + "кг!");

var x = 640;
var y = 8;
var z = x / y;
System.out.println("Всего работников в компании - " + z + " человек");
System.out.println(z = z + 94);
System.out.println(x = z * y);
System.out.println("Если в компании работает " + z + " человека, то всего " + x +" часов работы может быть поделено между сотрудниками");
    }
}