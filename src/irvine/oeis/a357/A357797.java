package irvine.oeis.a357;

import irvine.oeis.a359.A359721;

/**
 * A357797 a(n) = coefficient of x^n in the power series A(x) such that: x = Sum_{n=-oo..+oo} (-1)^n * x^n * (2 + x^n)^n * A(x)^n.
 * @author Gregory Morse
 */
public class A357797 extends A359721 {

  /** Construct the sequence. */
  public A357797() {
    super(2);
  }
}
