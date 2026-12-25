package irvine.oeis.a166;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A166353 Exponential Riordan array [1+x*tan(x/2),x].
 * @author Gregory Morse
 */
public class A166353 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A166353() {
    super(0, "1+x*tan(x/2)", "x");
  }
}
