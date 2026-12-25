package irvine.oeis.a242;

import irvine.oeis.base.DecimalSumCounts;

/**
 * A242614 Triangle read by rows: row n contains numbers with sum of digits = n, and not greater than the n-th repunit (cf. A007953 and A002275).
 * @author Gregory Morse
 */
public class A242614 extends DecimalSumCounts {

  /** Construct the sequence. */
  public A242614() {
    super(0, Type.REPUNIT_ROWS);
  }
}
