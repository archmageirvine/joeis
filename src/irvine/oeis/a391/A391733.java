package irvine.oeis.a391;

import irvine.oeis.base.BinaryRunLengthFilter;

/**
 * A391733 Numbers in whose binary expansion there is exactly one run of 1-bits with an odd length, while all other runs of 1-bits are of an even length (or absent).
 * @author Gregory Morse
 */
public class A391733 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A391733() {
    super(A391733::oneOdd);
  }

  private static boolean oneOdd(final int[] runs) {
    int count = 0;
    for (int k = 0; k < runs.length; k += 2) {
      count += runs[k] & 1;
    }
    return count == 1;
  }
}
