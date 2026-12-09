package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A175413 Those positive integers n that when written in binary, the lengths of the runs of 1 are distinct and the lengths of the runs of 0's are distinct.
 * @author Gregory Morse
 */
public class A175413 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A175413() {
    super(A175413::distinct);
  }

  static boolean distinct(final int[] runs) {
    return BinaryRunLengthStatistic.distinct(runs, 0) && BinaryRunLengthStatistic.distinct(runs, 1);
  }
}
