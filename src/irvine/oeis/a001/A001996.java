package irvine.oeis.a001;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A001996 Number of partitions of n into parts 2, 3, 4, 5, 6, 7.
 * @author Sean A. Irvine
 */
public class A001996 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A001996() {
    super(new long[] {1},
      new long[] {1, 0, -1, -1, -1, 0, 0, 1, 2, 2, 1, 0, -2, -2, -2, -2, 0, 1, 2, 2, 1, 0, 0, -1, -1, -1, 0, 1});
  }
}
