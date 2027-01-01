package irvine.oeis.a359;

/**
 * A359723 a(n) = coefficient of x^n in the power series A(x) such that: x = Sum_{n=-oo..+oo} (-1)^n * x^n * (3 + x^n)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A359723 extends A359721 {

  /** Construct the sequence. */
  public A359723() {
    super(3);
  }
}
