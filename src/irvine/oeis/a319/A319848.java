package irvine.oeis.a319;

import irvine.oeis.triangle.DivisorRows;

/**
 * A319848 Irregular triangle read by rows in which row n lists the even divisors of n in decreasing order together with the odd divisors of n in decreasing order.
 * @author Gregory Morse
 */
public class A319848 extends DivisorRows {

  /** Construct the sequence. */
  public A319848() {
    super(1, 1, n -> parity(divisors(n), true, true, true));
  }
}
