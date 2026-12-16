package irvine.oeis.a359;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A359919 a(n) = coefficient of x^n in A(x) such that x^2 = Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (A(x)^(3*n) - 1/A(x)^(3*n+1)).
 * @author Gregory Morse
 */
public class A359919 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A359919() {
    super(1, 2);
  }
}
