//print a value instead of object address

class A
{
int a=100;
 public String toString()
  {
   return ""+a; 
  }
  public static void main(String[] args)
  {
   A x=new A();
   System.out.print(x);
   }

}

/* class Object
{
 public String toString()
{
 return getClass().getName()+"@"+hashcode();
}
} */
//A@123467 here class name is printed by getclass method & getname prints the hashcode 

/*E:\online gdb compiler\Exception handling\toString method>java A
100  */