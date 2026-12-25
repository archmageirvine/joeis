package irvine.oeis.a185;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A185815 Exponential Riordan array (log(1/(1-x)), x*A005043(x)).
 * @author Gregory Morse
 */
public class A185815 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A185815() {
    super(0, "log(1/(1-x))", "x*((2/(1-x+sqrt(1-2*x-3*x^2)))/(1+x*(2/(1-x+sqrt(1-2*x-3*x^2)))))");
  }
}
