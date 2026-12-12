package irvine.oeis.a356;

/**
 * A356094 a(n) = denominator((prime(n)-1)/prime(n)#), where prime(n)# = A002110(n) is the n-th primorial.
 * @author Gregory Morse
 */
public class A356094 extends A356093 {

  /** Construct the sequence. */
  public A356094() {
    super(true);
  }
}
