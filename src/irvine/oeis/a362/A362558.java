package irvine.oeis.a362;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A362558 Number of integer partitions of n without a nonempty initial consecutive subsequence summing to n/2.
 * @author Gregory Morse
 */
public class A362558 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A362558() {
    super(0, true, p -> {
      long balance = sum(p);
      for (final int v : p) {
        balance -= 2L * v;
        if (balance <= 0) {
          return balance != 0;
        }
      }
      return true;
    });
  }
}
