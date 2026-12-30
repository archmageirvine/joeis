package irvine.oeis.a351;

import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A351205 Numbers whose binary expansion does not have all distinct runs.
 * @author Gregory Morse
 */
public class A351205 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A351205() {
    super(runs -> !BinaryRunLengthStatistic.distinct(runs, 0) || !BinaryRunLengthStatistic.distinct(runs, 1));
  }
}
