package irvine.oeis.a147;

import irvine.oeis.triangle.ExponentialRiordanTriangle;

/**
 * A147312 Riordan array [1,log(sec(x)+tan(x))].
 * @author Gregory Morse
 */
public class A147312 extends ExponentialRiordanTriangle {

  /** Construct the sequence. */
  public A147312() {
    super(0, "1", "log(sec(x)+tan(x))");
  }
}
