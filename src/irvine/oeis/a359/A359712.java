package irvine.oeis.a359;

/**
 * A359712 a(n) = coefficient of x^n in A(x) such that 2 = Sum_{n=-oo..+oo} (-x)^n * (2*A(x) + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A359712 extends A359711 {

  /** Construct the sequence. */
  public A359712() {
    super(2);
  }
}
