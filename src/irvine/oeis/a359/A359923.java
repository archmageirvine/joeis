package irvine.oeis.a359;

/**
 * A359923 a(n) = coefficient of x^n in A(x) where x = Sum_{n=-oo..+oo} (-1)^(n-1) * x^n * (3 + x^n*A(x)^n)^n.
 * @author Gregory Morse
 */
public class A359923 extends A359672 {

  /** Construct the sequence. */
  public A359923() {
    super(3);
  }
}
