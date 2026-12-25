package irvine.oeis.a185;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A185947 Exponential Riordan array (e^(mx),x*A000108(x)), m=2.
 * @author Gregory Morse
 */
public class A185947 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A185947() {
    super(0, "exp(2*x)", "x*(2/(1+sqrt(1-4*(x))))");
  }
}
