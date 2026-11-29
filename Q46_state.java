/*Nested Switch use karke country aur state selection program banao.*/ 


import java.util.*;

class Q46_state
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Press 1 for India");
        System.out.println("Press 2 for Nepal");
        System.out.println("Press 3 for Bhutan");
        System.out.println("Press 4 for Sri Lanka");
        System.out.println("Press 5 for China");

        System.out.print("Select Your Country: ");
        int a = sc.nextInt();

        switch(a)
        {
            case 1:
                System.out.println("You Select India");
                System.out.println("Select Your State:");
                System.out.println("1. Jharkhand");
                System.out.println("2. Bihar");
                System.out.println("3. West Bengal");
                System.out.println("4. Uttar Pradesh");

                int b = sc.nextInt();

                switch(b)
                {
                    case 1:
                        System.out.println("Jharkhand");
                        break;
                    case 2:
                        System.out.println("Bihar");
                        break;
                    case 3:
                        System.out.println("West Bengal");
                        break;
                    case 4:
                        System.out.println("Uttar Pradesh");
                        break;
                    default:
                        System.out.println("Invalid State");
                }
                break;

            case 2:
                System.out.println("You Select Nepal");
                System.out.println("Select Your Province:");
                System.out.println("1. Bagmati");
                System.out.println("2. Koshi");
                System.out.println("3. Madhesh");
                System.out.println("4. Gandaki");

                int c = sc.nextInt();

                switch(c)
                {
                    case 1:
                        System.out.println("Bagmati");
                        break;
                    case 2:
                        System.out.println("Koshi");
                        break;
                    case 3:
                        System.out.println("Madhesh");
                        break;
                    case 4:
                        System.out.println("Gandaki");
                        break;
                    default:
                        System.out.println("Invalid Province");
                }
                break;

            case 3:
                System.out.println("You Select Bhutan");
                System.out.println("Select Your District:");
                System.out.println("1. Thimphu");
                System.out.println("2. Paro");
                System.out.println("3. Punakha");
                System.out.println("4. Trongsa");

                int d = sc.nextInt();

                switch(d)
                {
                    case 1:
                        System.out.println("Thimphu");
                        break;
                    case 2:
                        System.out.println("Paro");
                        break;
                    case 3:
                        System.out.println("Punakha");
                        break;
                    case 4:
                        System.out.println("Trongsa");
                        break;
                    default:
                        System.out.println("Invalid District");
                }
                break;

            case 4:
                System.out.println("You Select Sri Lanka");
                System.out.println("Select Your Province:");
                System.out.println("1. Western");
                System.out.println("2. Central");
                System.out.println("3. Southern");
                System.out.println("4. Northern");

                int e = sc.nextInt();

                switch(e)
                {
                    case 1:
                        System.out.println("Western Province");
                        break;
                    case 2:
                        System.out.println("Central Province");
                        break;
                    case 3:
                        System.out.println("Southern Province");
                        break;
                    case 4:
                        System.out.println("Northern Province");
                        break;
                    default:
                        System.out.println("Invalid Province");
                }
                break;

            case 5:
                System.out.println("You Select China");
                System.out.println("Select Your Province:");
                System.out.println("1. Guangdong");
                System.out.println("2. Sichuan");
                System.out.println("3. Yunnan");
                System.out.println("4. Hubei");

                int f = sc.nextInt();

                switch(f)
                {
                    case 1:
                        System.out.println("Guangdong");
                        break;
                    case 2:
                        System.out.println("Sichuan");
                        break;
                    case 3:
                        System.out.println("Yunnan");
                        break;
                    case 4:
                        System.out.println("Hubei");
                        break;
                    default:
                        System.out.println("Invalid Province");
                }
                break;

            default:
                System.out.println("Invalid Country Selection");
                break;
        }

        sc.close();
    }
}
