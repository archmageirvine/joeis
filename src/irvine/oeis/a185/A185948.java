package irvine.oeis.a185;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A185948 Exponential Riordan array (e^(mx),x*A000108(x)), m=3.
 * @author Gregory Morse
 */
public class A185948 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A185948() {
    super(0, "exp(3*x)", "x*(2/(1+sqrt(1-4*(x))))");
  }
}
