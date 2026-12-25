package irvine.oeis.a147;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A147308 Riordan array [sech(x), arcsin(tanh(x))].
 * @author Gregory Morse
 */
public class A147308 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A147308() {
    super(0, "sech(x)", "asin(tanh(x))");
  }
}
