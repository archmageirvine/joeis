package irvine.oeis.a319;

import irvine.oeis.triangle.DivisorRows;

/**
 * A319846 Irregular triangle read by rows in which row n lists the odd divisors of n in decreasing order together with the even divisors of n in decreasing order.
 * @author Gregory Morse
 */
public class A319846 extends DivisorRows {

  /** Construct the sequence. */
  public A319846() {
    super(1, 1, n -> parity(divisors(n), false, true, true));
  }
}
