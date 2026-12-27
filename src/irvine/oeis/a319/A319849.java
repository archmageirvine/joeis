package irvine.oeis.a319;

import irvine.oeis.triangle.DivisorRows;

/**
 * A319849 Irregular triangle read by rows in which row n lists the even divisors of n in increasing order together with the odd divisors of n in increasing order.
 * @author Gregory Morse
 */
public class A319849 extends DivisorRows {

  /** Construct the sequence. */
  public A319849() {
    super(1, 1, n -> parity(divisors(n), true, false, false));
  }
}
