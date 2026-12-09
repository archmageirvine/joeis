package irvine.oeis.a328;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A328869 Numbers whose lengths of runs of 1's in their reversed binary expansion are weakly increasing.
 * @author Gregory Morse
 */
public class A328869 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A328869() {
    super(A328869::weaklyDecreasing);
  }

  static boolean weaklyDecreasing(final int[] runs) {
    for (int k = 2; k < runs.length; k += 2) {
      if (runs[k] > runs[k - 2]) {
        return false;
      }
    }
    return true;
  }
}
