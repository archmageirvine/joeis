package irvine.oeis.a166;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A166357 Exponential Riordan array [1+x*arctanh(x), x].
 * @author Gregory Morse
 */
public class A166357 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A166357() {
    super(0, "1+x*atanh(x)", "x");
  }
}
