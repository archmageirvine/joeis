package irvine.oeis.a359;

/**
 * A359724 a(n) = coefficient of x^n in the power series A(x) such that: x = Sum_{n=-oo..+oo} (-1)^n * x^n * (4 + x^n)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A359724 extends A359721 {

  /** Construct the sequence. */
  public A359724() {
    super(4);
  }
}
