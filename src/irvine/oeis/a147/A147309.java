package irvine.oeis.a147;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A147309 Riordan array [sec(x), log(sec(x) + tan(x))].
 * @author Gregory Morse
 */
public class A147309 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A147309() {
    super(0, "sec(x)", "log(sec(x)+tan(x))");
  }
}
