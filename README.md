# Assignments-Airtribe


1. What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.
  I predicted like the double to byte will give error but it was typecasted correctly i thought the double is b bigger so data loss will happen but after reading learing it with ai then it told we are using (byte) so java know we are intentionally doing it so no error will through.
and for the switch case statement i predicted two will print but i missed that there is no break so three also printed.


What is the difference between the static variable totalProducts and the instance variable name?
 1.  static variable means it is used as common variable for all the objects that is created for the class.
 2.  totalProducts will store the total products count as class level, when ever we create a object then the constructor will increment the totalProducts static variable with 1.
 3.  instance variable name is used to name the current product name, it is at object level. each object has its own name.
 4.  the difference is static variable will show the same value on any object but the instance will show different values specific to each object.
 5.  static variable can be called without the object is created Product.totalProducts like this but instance variable cant.
    
What does the copy constructor do, and why does changing p2.name not change p1.name?
  1. copy constructor will receive a object in the parameter and it will assign its values to the current values and return a new object with the other objects specification or copy.
  2. p2.name is seperate object name because it is a instance variable. it has its own memory storage and p1 has its own storage.

Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?
  1. Java knows if we convert big values like double to int small values then a data loss will happen.
  2. so java dont want our data to get loss so it will throw error  lossy conversion.
  3. if we write (int) then java will know that the user intentionally doing conversion so i will not throw the compilation error like that.
  4. decimal numbers will get turncated.


