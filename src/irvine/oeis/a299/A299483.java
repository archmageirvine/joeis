package irvine.oeis.a299;

import irvine.oeis.triangle.DivisorRows;

/**
 * A299483 Irregular triangle read by rows in which row n lists the odd divisors of n in increasing order together with the even divisors of n in decreasing order.
 * @author Gregory Morse
 */
public class A299483 extends DivisorRows {

  /** Construct the sequence. */
  public A299483() {
    super(1, 1, n -> parity(divisors(n), false, false, true));
  }
}
