package irvine.oeis.a359;

/**
 * A359922 a(n) = coefficient of x^n in A(x) where x = Sum_{n=-oo..+oo} (-1)^(n-1) * x^n * (2 + x^n*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A359922 extends A359672 {

  /** Construct the sequence. */
  public A359922() {
    super(2);
  }
}
