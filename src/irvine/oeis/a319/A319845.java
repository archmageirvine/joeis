package irvine.oeis.a319;

import irvine.oeis.triangle.DivisorRows;

/**
 * A319845 Irregular triangle read by rows in which row n lists the even divisors of n in increasing order together with the odd divisors of n in decreasing order.
 * @author Gregory Morse
 */
public class A319845 extends DivisorRows {

  /** Construct the sequence. */
  public A319845() {
    super(1, 1, n -> parity(divisors(n), true, false, true));
  }
}
