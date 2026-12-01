package service;
final class Validacao {
 static String texto(String s){if(s==null||s.isBlank())throw new IllegalArgumentException("Campo obrigatório");return s.trim();}
 static <T> T existe(T x){if(x==null)throw new IllegalArgumentException("Registro não encontrado");return x;}
}