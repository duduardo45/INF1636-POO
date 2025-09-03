#include <cstdio>
typedef struct data {
    int dia;
    int mes;
    int ano;
} Data;
Data *dtCria(int d,int m,int a) {
    Data* dt = new Data;
    dt->dia = d;
    dt->mes = m;
    dt->ano = a;
    return dt;
}
int dtGet(Data *dt,int e) {
    if(e==1) return dt->dia;
    if(e==2) return dt->mes;
    if(e==3) return dt->ano;
    return -1;
}
char *dtGetString(Data *dt) {
    char* s = new char[11];
    sprintf(s,"%02d/%02d/%04d",dt->dia,dt->mes,dt->ano);
    return s;
}
int dtComp(Data *d1,Data *d2) {
    if(d1->ano > d2->ano) return 1;
    if(d1->ano < d2->ano) return -1;
    if(d1->mes > d2->mes) return 1;
    if(d1->mes < d2->mes) return -1;
    if(d1->dia > d2->dia) return 1;
    if(d1->dia < d2->dia) return -1;
    return 0;
}