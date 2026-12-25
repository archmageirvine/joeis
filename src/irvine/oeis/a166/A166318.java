package irvine.oeis.a166;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A166318 Exponential Riordan array [sech(2x), arctan(tanh(x))].
 * @author Gregory Morse
 */
public class A166318 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A166318() {
    super(0, "sech(2*x)", "atan(tanh(x))");
  }
}
