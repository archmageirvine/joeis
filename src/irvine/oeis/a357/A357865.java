package irvine.oeis.a357;

import irvine.oeis.PartitionRunStatistics;

/**
 * A357865 Number of integer partitions of n whose run-sums are not weakly increasing.
 * @author Gregory Morse
 */
public class A357865 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A357865() {
    super(0, false, p -> {
      final int[] r = sums(p);
      for (int k = 1; k < r.length; ++k) {
        if (r[k] > r[k - 1]) {
          return true;
        }
      }
      return false;
    });
  }
}
