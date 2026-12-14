import java.lang.reflect.*;
import java.time.format.DateTimeParseException;
public class PruebasSemanaV {
    static int total;
    static CitaMedica cita(){return new CitaMedica("Paciente", "Medico", "25/11/2026");}
    static void check(boolean ok, String id){if(!ok)throw new AssertionError(id);total++;System.out.println("PASS "+id);}
    static void accion(CitaMedica c,int a){switch(a){case 0->c.confirmar();case 1->c.cancelar();case 2->c.completar();case 3->c.marcarNoAsistio();}}
    static CitaMedica inicial(int s){CitaMedica c=cita();switch(s){case 1->c.confirmar();case 2->c.cancelar();case 3->{c.confirmar();c.completar();}case 4->c.marcarNoAsistio();}return c;}
    static void invalido(String p,String m,String f,String id){boolean rechazo=false;try{new CitaMedica(p,m,f);}catch(IllegalArgumentException|DateTimeParseException e){rechazo=true;}check(rechazo,id);}
    public static void main(String[] args){
        String[] nombres={"Pendiente","Confirmada","Cancelada","Completada","No asistio"};
        int[][] esperado={{1,2,0,4},{1,2,3,4},{2,2,2,2},{3,3,3,3},{4,4,4,4}};
        for(int s=0;s<5;s++)for(int a=0;a<4;a++){CitaMedica c=inicial(s);accion(c,a);check(c.obtenerEstado().equals(nombres[esperado[s][a]]),"Matriz "+s+"/"+a);}
        check(java.util.Arrays.stream(CitaMedica.class.getDeclaredMethods()).noneMatch(m->m.getName().equals("cambiarEstado")),"D01 sin mutador directo");
        check(java.util.Arrays.stream(CitaMedica.class.getDeclaredClasses()).allMatch(t->Modifier.isPrivate(t.getModifiers())),"D03 tipos de estado privados");
        invalido("","M","25/11/2026","D02 paciente vacio");
        invalido("P","  ","25/11/2026","D02 medico vacio");
        invalido("P","M","invalid","D02 fecha invalida");
        invalido(null,"M","25/11/2026","Paciente nulo");
        invalido("P",null,"25/11/2026","Medico nulo");
        invalido("P","M",null,"Fecha nula");
        invalido("P","M","29/02/2026","Fecha imposible");
        check(new CitaMedica("P","M","29/02/2028").obtenerEstado().equals("Pendiente"),"Fecha bisiesta valida");
        System.out.println("TOTAL: "+total+" pruebas aprobadas");
    }
}
