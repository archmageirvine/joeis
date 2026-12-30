package irvine.oeis.a202;

import irvine.oeis.StretchedRiordanTriangle;

/**
 * A202328 Triangle T(n,k) = coefficient of x^n in expansion of [x(1+x^2)/(1-x^2)]^k = sum(n&gt;=k, T(n,k) x^n).
 * @author Gregory Morse
 */
public class A202328 extends StretchedRiordanTriangle {

  /** Construct the sequence. */
  public A202328() {
    super("(1+x^2)/(1-x^2)", "(1+x^2)/(1-x^2)");
    setOffset(1);
  }
}
