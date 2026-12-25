package irvine.oeis.a159;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A159830 Exponential Riordan array [exp(exp(x)-1-2x),x].
 * @author Gregory Morse
 */
public class A159830 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A159830() {
    super(0, "exp(exp(x)-1-2*x)", "x");
  }
}
