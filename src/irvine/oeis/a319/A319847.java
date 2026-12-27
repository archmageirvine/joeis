package irvine.oeis.a319;

import irvine.oeis.triangle.DivisorRows;

/**
 * A319847 Irregular triangle read by rows in which row n lists the odd divisors of n in increasing order together with the even divisors of n in increasing order.
 * @author Gregory Morse
 */
public class A319847 extends DivisorRows {

  /** Construct the sequence. */
  public A319847() {
    super(1, 1, n -> parity(divisors(n), false, false, false));
  }
}
