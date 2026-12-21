package irvine.oeis.a392;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A392699 Numbers whose prime indices are the first sums of some 0-prepended composition into parts &gt; 1.
 * @author Gregory Morse
 */
public class A392699 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A392699() {
    super(true, p -> {
      int sum = 0;
      for (int k = p.length - 1; k >= 0; --k) {
        sum = p[k] - sum;
        if (sum < 2) {
          return false;
        }
      }
      return true;
    });
  }
}
