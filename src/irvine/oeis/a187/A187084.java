package irvine.oeis.a187;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A187084 Exponential Riordan array (1,4*x+6*x^2+4*x^3+x^4).
 * @author Gregory Morse
 */
public class A187084 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A187084() {
    super(1, 1, "1", "4*x+6*x^2+4*x^3+x^4");
  }
}
