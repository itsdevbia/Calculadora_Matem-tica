package seminario_java;

import java.util.Scanner;

import java.text.NumberFormat;
import java.util.Locale; //usado para adaptar o programa a uma certa região (moeda/datas/idioma)
import java.text.DecimalFormat;
import java.text.SimpleDateFormat; //usado para validar se a data digitada esta valida
import java.time.LocalDate; //usado para representar datas de forma moderna no java
import java.time.format.DateTimeFormatter; // usado para definir o formato
import java.time.temporal.ChronoUnit; //usado para calcular a diferença em dias 




public class Seminario_java{


    public static void main(String[] args) {
         Scanner scanner = new Scanner (System.in);
         SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
         sdf.setLenient(false);
         DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
         LocalDate data1;
         LocalDate data2;
         long dias;
        
        int opcoes;
        
       
        System.out.println("1 - JUROS SIMPLES");
        System.out.println("2 - JUROS COMPOSTOS");
        System.out.println("3 - FLUXO DE CAIXA (VALOR PRESENTE)");
        System.out.println("4 - DUPLICATAS");
        System.out.println("Escolha uma opcao: ");
        opcoes = scanner.nextInt();
        System.out.println("------------------------------------- ");
        
        switch(opcoes) { //tipo um if so q mais direto
            case 1: //é usado como um "caso escolha 1..."
                

                System.out.println("Possui o valor da taxa de juros, sim (1) ou nao (2): ");
                double it = scanner.nextDouble();
               
                if( it == 1){
                    // usuario possui a taxa
                System.out.println("Digite o valor presente: ");
                double vp = scanner.nextDouble();
                System.out.println("Digite a taxa de juros: ");
                double i = scanner.nextDouble();
                System.out.println("A taxa esta ao mes (1) ou ao ano (2)? ");
                int tipoi = scanner.nextInt();
                System.out.println("Digite o tempo de aplicacao: ");
                double n = scanner.nextDouble();
                 System.out.println("O tempo esta ao mes (1) ou ao ano (2)? ");
                int tipon = scanner.nextInt();
                
                    if (tipoi == 1 && tipon == 2) {
                    n = n * 12; //anos para meses
                } 
                else if (tipoi == 2 && tipon == 1) {
                    n = n/12; //ano para mes
                }
                
                double taxa = i/100;
                double jurossimples = vp * taxa * n;
                
                //adicionando valor futuro
                double valorF = jurossimples + vp; 
                // usado para formatar a moeda do juros simples
               String formatado = NumberFormat
                       .getCurrencyInstance(new Locale("pt", "BR")) //getCurrencyInstance é da classe NumberFormat, para formatar numeros de acordo com a localidade
                       .format(jurossimples);
               formatado = formatado.replace("\u00A0", " ");
               System.out.println("O rendimento em Juros simples foi de: " +formatado);
               
               // usado para formatar a moeda do Valor Final
               String forma = NumberFormat
                       .getCurrencyInstance(new Locale("pt", "BR"))
                       .format(valorF);
               forma = forma.replace("\u00A0", " ");
               System.out.println("O valor final  sera de: "+ forma);
               
            
                
                } else if (it == 2) {
                System.out.println("Digite o valor presente: ");
                double vP = scanner.nextDouble();
                System.out.println("Digite o Juros: ");
                double juros = scanner.nextDouble();
                System.out.println("Digite o tempo: ");
                double t = scanner.nextDouble();
                
                it = juros / (vP * t);
                System.out.printf("Taxa: %.2f%%\n", it * 100);
                         return;
                }
           
                    break;
 
                
                
            case 2: 

                System.out.println("Possui o valor da taxa de juros, sim (1) ou nao (2): ");
                double itax = scanner.nextDouble();
                
                 if( itax == 1){
                    // usuario possui a taxa
                System.out.println("Digite o valor presente: ");
                double valorp = scanner.nextDouble();
                System.out.println("Digite a taxa de juros: ");
                double taxaj = scanner.nextDouble();
                System.out.println("A taxa esta ao mes (1) ou ao ano (2)? ");
                int tipotaxaj = scanner.nextInt();
                System.out.println("Digite o tempo de aplicacao: ");
                double temp = scanner.nextDouble();
                 System.out.println("O tempo esta ao mes (1) ou ao ano (2)? ");
                int tipotemp = scanner.nextInt();
                
                
                 if (tipotaxaj == 1 && tipotemp == 2) {
                    temp = temp * 12; //anos para meses
                } 
                else if (tipotaxaj == 2 && tipotemp == 1) {
                    temp = temp/12; //ano para mes
                }
                
                 
                double taxa2 = taxaj/100;
                
                
                double somatax = 1 + taxa2;
                double taxaelev = Math.pow(somatax, temp);
                double jurosquase = valorp * taxaelev;
                double juroscompostos = jurosquase - valorp;
                
  
                // usado para formatar a moeda do Juros Compostos
                 String format = NumberFormat
                       .getCurrencyInstance(new Locale("pt", "BR"))
                       .format(juroscompostos);
               format = format.replace("\u00A0", " ");
               System.out.println("O rendimento em Juros compostos foi de: "+ format);
              
               //adicionando o valor futuro/final e formatando a moeda
               double vf;
               vf = jurosquase;
                        String form = NumberFormat
                       .getCurrencyInstance(new Locale("pt", "BR"))
                       .format(vf);
               form = form.replace("\u00A0", " ");
               System.out.println("O valor futuro sera de: "+ form);
               
                } else if (itax == 2) {
                System.out.println("Digite o valor presente: ");
                double valP = scanner.nextDouble();
                System.out.println("Digite o valor futuro: ");
                double valF = scanner.nextDouble();
                System.out.println("Digite o tempo: ");
                double n = scanner.nextDouble();
                
              
                itax = Math.pow(valF/valP,1.0/n)-1;
                System.out.printf("Taxa: %.2f%%\n", itax * 100);
                         return;
                }
           
               break;
                
                
                case 3:
                 // para fluxo de caixa (Valor Presente)
                 
                  System.out.print("Digite a quatidade de periodos: "); //quantas vezes irá aparecer o looping
                  int n1 = scanner.nextInt();
                  System.out.print("Digite a taxa: ");
                  double iTax = scanner.nextDouble();
                  System.out.println("------------------------------------- ");
                  
                 double iTaxa = iTax/100;
                 double vPl = 0;
                 
                 for (int periodo = 1; periodo <= n1; periodo++) { //looping de periodo
                  System.out.println("Periodo " + periodo);

                 System.out.print("Insira o tempo: ");
                int temP = scanner.nextInt();
                 
                
                 System.out.print("Digite o Valor Futuro do respectivo periodo:");
                 double vF = scanner.nextDouble();

                double vp = vF / Math.pow(1 + iTaxa, temP);
                vPl += vp; //realiza a somatoria      
                
                
                
                        String form = NumberFormat
                       .getCurrencyInstance(new Locale("pt", "BR")) //getCurrencyInstance é da classe NumberFormat, para formatar numeros de acordo com a localidade
                       .format(vp);
                        form = form.replace("\u00A0", " ");
                        System.out.println("O Valor Presente e de: " + form); //mostra o valor presente em cada periodo
                        
         }
                 System.out.println("------------------------------------- ");
                        String formatado = NumberFormat
                       .getCurrencyInstance(new Locale("pt", "BR")) //getCurrencyInstance é da classe NumberFormat, para formatar numeros de acordo com a localidade
                       .format(vPl);
                 formatado = formatado.replace("\u00A0", " ");
                 System.out.println("Somatoria dos Valores Presentes: " + formatado); //mostra a somatoria

       
        System.out.println(); 
                break;
        
                case 4:
                    // para Duplicatas 
                    
                    System.out.println("Digite o valor nominal: ");
                    double N = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println(); 
                    
                    
                    System.out.println("Digite a taxa (% ao mes): ");
                    double TaxaMes = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.println();
                    
                    String dataInicio;
                    String dataFim;
                    
                    while (true){ //data inicial 
                        System.out.println("Digite a data inicial (dd/MM//yyyy): ");
                        dataInicio = scanner.nextLine();
                        
                        try {
                            sdf.parse(dataInicio);
                            
                            int ano = Integer.parseInt(dataInicio.substring(6));
                            if (ano <= 1900) throw new Exception();
                            
                            break;
                        }
                        
                        catch (Exception e) {
                            System.out.println("Data invalida!!"); 
                        }     
                    }
            
                    while (true) { //data final
                        System.out.println("Digite a data final (dd/MM/yyyy): "); 
                        dataFim = scanner.nextLine();
                        
                        try {
                            sdf.parse(dataFim);
                            
                            int ano2 = Integer.parseInt(dataFim.substring(6));
                            if (ano2 <= 1900) throw new Exception();
                            
                            break;
                        }
                        catch (Exception e) {
                            System.out.println("Data invalida!"); 
                        }
                        
                    }
                    
                    //conversao de datas
                    data1 = LocalDate.parse(dataInicio, formatter);
                    data2 = LocalDate.parse(dataFim, formatter);
                    
                    //calculo de dias
                    dias = ChronoUnit.DAYS.between(data1, data2);
                    
                    if (dias < 0) {
                        System.out.println("Erro: data final menor que inicial!");
                        break;
                    }
                    
                    System.out.println("Quantidade de dias: "+dias);
                    
                    double taxas = (TaxaMes / 100) / 30;
                    
                    double D = N * taxas * dias;
                    double VL = N - D;
                    
                    System.out.println("Valor do desconto: "+D);
                    System.out.println("Valor liquido: "+VL);
                    
                    break;
                    
                 
       
    } //fechamento do switch
    
        
        
        
        
        
        
        
        
        
        
        
    }
}

