package irvine.oeis.a382;

import irvine.oeis.PartitionRunStatistics;

/**
 * A382076 Number of integer partitions of n whose run-sums are not all equal.
 * @author Gregory Morse
 */
public class A382076 extends PartitionRunStatistics {

  /** Construct the sequence. */
  public A382076() {
    super(0, false, p -> {
      final int[] r = sums(p);
      for (final int v : r) {
        if (v != r[0]) {
          return true;
        }
      }
      return false;
    });
  }
}
