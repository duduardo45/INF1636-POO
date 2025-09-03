#include "Data.h" 
#include <stdio.h> 
 
int main(void) { 
 Data *d1=dtCria(9,6,1961); 
 Data *d2=dtCria(20,8,2018); 
 int r; 
 
 r=dtComp(d1,d2); 
 if(r > 0) 
  printf("%s é posterior a %s\n",dtGetString(d2),dtGetString(d1)); 
 else 
  if (r < 0) 
   printf("%s é anterior a %s\n",dtGetString(d1),dtGetString(d2)); 
  else 
   printf("%s e %s sao iguais\n",dtGetString(d1),dtGetString(d2)); 
}