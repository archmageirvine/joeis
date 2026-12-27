package irvine.oeis.a299;

import irvine.oeis.triangle.DivisorRows;

/**
 * A299481 Irregular triangle read by rows in which row n lists the odd divisors of n in decreasing order together with the even divisors of n in increasing order.
 * @author Gregory Morse
 */
public class A299481 extends DivisorRows {

  /** Construct the sequence. */
  public A299481() {
    super(1, 1, n -> parity(divisors(n), false, true, false));
  }
}
