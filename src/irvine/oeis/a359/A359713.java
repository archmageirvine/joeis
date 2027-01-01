package irvine.oeis.a359;

/**
 * A359713 a(n) = coefficient of x^n in A(x) such that 3 = Sum_{n=-oo..+oo} (-x)^n * (3*A(x) + x^(n-1))^(n+1).
 * @author Gregory Morse
 */
public class A359713 extends A359711 {

  /** Construct the sequence. */
  public A359713() {
    super(3);
  }
}
