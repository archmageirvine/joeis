package irvine.oeis.a147;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A147311 Riordan array [1, arcsin(tanh(x))].
 * @author Gregory Morse
 */
public class A147311 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A147311() {
    super(0, "1", "asin(tanh(x))");
  }
}
