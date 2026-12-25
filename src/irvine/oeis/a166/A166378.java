package irvine.oeis.a166;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A166378 Exponential Riordan array [1+x^2*sec(x), x].
 * @author Gregory Morse
 */
public class A166378 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A166378() {
    super(0, "1+x^2*sec(x)", "x");
  }
}
