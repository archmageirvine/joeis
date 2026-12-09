package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A328592 Numbers whose binary expansion has all different lengths of runs of 1's.
 * @author Gregory Morse
 */
public class A328592 extends PrependSequence {

  /** Construct the sequence. */
  public A328592() {
    super(1, new BinaryRunLengthFilter(runs -> BinaryRunLengthStatistic.distinct(runs, 1)) { }, Z.ZERO);
  }
}
