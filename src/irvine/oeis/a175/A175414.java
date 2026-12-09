package irvine.oeis.a175;

import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A175414 Those positive integers that when written in binary, the lengths of the runs of 1 are distinct and the lengths of the runs of 0's are distinct, and at least one run of 0's is the same length as a run of 1's.
 * @author Gregory Morse
 */
public class A175414 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A175414() {
    super(runs -> A175413.distinct(runs) && BinaryRunLengthStatistic.sharedLength(runs));
  }
}
