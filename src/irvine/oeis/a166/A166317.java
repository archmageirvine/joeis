package irvine.oeis.a166;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A166317 Exponential Riordan array [sec(2x), arctanh(tan(x))].
 * @author Gregory Morse
 */
public class A166317 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A166317() {
    super(0, "sec(2*x)", "atanh(tan(x))");
  }
}
