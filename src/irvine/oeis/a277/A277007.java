package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A277007 Number of maximal runs of 1-bits (in binary expansion of n) such that the length of run &gt; 1 + the total number of zeros anywhere right of that run.
 * @author Gregory Morse
 */
public class A277007 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A277007() {
    super(0, Z.ZERO, A277007::longOneRuns);
  }

  private static Z longOneRuns(final int[] runs) {
    int zeros = 0;
    int count = 0;
    for (int k = runs.length - 1; k >= 0; --k) {
      if ((k & 1) == 1) {
        zeros += runs[k];
      } else if (runs[k] > zeros + 1) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
