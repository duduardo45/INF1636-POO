typedef struct data Data; 
Data *dtCria(int d,int m,int a); 
int dtGet(Data *dt,int e); 
char *dtGetString(Data *dt); 
int dtComp(Data *d1,Data *d2);