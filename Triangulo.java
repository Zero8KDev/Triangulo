class Triangulo
{
    public static void main(String args[])
    {

        if(args.length == 0)
        {
            System.out.println("Você precisa digitar um número inteiro positivo.");
            return;
        }

        int n = Integer.parseInt(args[0]);

        if(n <= 0)
        {
            System.out.println("Você precisa digitar um número inteiro positivo.");
            return;
        }


        for(int i = 1; i <= n; i++)
        {
            for(int j = 1; j <= i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("criado por Gustavo");
    }
}
