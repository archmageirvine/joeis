package irvine.oeis.a010;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A010369 Number of points of L1 norm 2n in root system version of E_8 lattice.
 * @author Sean A. Irvine
 */
public class A010369 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A010369() {
    super(new long[] {1, 0, 120, 0, 1948, 1024, 11592, 7168, 21830, 7168, 11592, 1024, 1948, 0, 120, 0, 1},
      new long[] {1, 0, -8, 0, 28, 0, -56, 0, 70, 0, -56, 0, 28, 0, -8, 0, 1});
  }
}
