package irvine.oeis.a359;

import irvine.oeis.gf.ImplicitThetaSeries;

/**
 * A359924 a(n) = coefficient of x^n in A(x) such that 2/x = Sum_{n=-oo..+oo} x^(n*(3*n+1)/2) * (A(x)^(3*n) - 1/A(x)^(3*n+1)).
 * @author Gregory Morse
 */
public class A359924 extends ImplicitThetaSeries {

  /** Construct the sequence. */
  public A359924() {
    super(2, -1);
  }
}
