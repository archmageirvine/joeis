package irvine.oeis.a385;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A385343 Exponential Riordan array (1, arcsin(x)).
 * @author Gregory Morse
 */
public class A385343 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A385343() {
    super(0, "1", "asin(x)");
  }
}
