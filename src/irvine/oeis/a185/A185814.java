package irvine.oeis.a185;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A185814 Exponential Riordan array (e^x,A005043(x)).
 * @author Gregory Morse
 */
public class A185814 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A185814() {
    super(0, "exp(x)", "x*((2/(1-x+sqrt(1-2*x-3*x^2)))/(1+x*(2/(1-x+sqrt(1-2*x-3*x^2)))))");
  }
}
