package irvine.oeis.a350;

import irvine.oeis.RestrictedThreeSquares;

/**
 * A350021 Number of ways to write n as w^4 + x^2 + y^2 + z^2 with x - y a power of two (including 2^0 = 1).
 * @author Gregory Morse
 */
public class A350021 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A350021() {
    super(1, w -> w * w * w * w, (w, x, y, z) -> x > y && Long.bitCount(x - y) == 1);
  }
}
