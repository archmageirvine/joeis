package irvine.oeis.a242;

import irvine.oeis.base.DecimalSumCounts;

/**
 * A242622 a(n) = number of numbers with digit sum n, not greater than the n-th repunit (cf. A052222).
 * @author Gregory Morse
 */
public class A242622 extends DecimalSumCounts {

  /** Construct the sequence. */
  public A242622() {
    super(0, Type.REPUNIT_COUNT);
  }
}
