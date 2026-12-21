package irvine.oeis.a392;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A392696 Numbers whose reversed prime indices are the 0-prepended first sums of some finite sequence of nonnegative integers.
 * @author Gregory Morse
 */
public class A392696 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A392696() {
    super(true, p -> {
      int sum = 0;
      for (final int index : p) {
        sum = index - sum;
        if (sum < 0) {
          return false;
        }
      }
      return true;
    });
  }
}
