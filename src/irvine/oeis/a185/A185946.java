package irvine.oeis.a185;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A185946 Exponential Riordan array (e^(x), x*A000108(x)).
 * @author Gregory Morse
 */
public class A185946 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A185946() {
    super(0, "exp(x)", "x*(2/(1+sqrt(1-4*(x))))");
  }
}
