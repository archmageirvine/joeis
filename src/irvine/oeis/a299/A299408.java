package irvine.oeis.a299;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A299408 Number of partitions of n whose minimal excluded multiplicity is even.
 * @author Gregory Morse
 */
public class A299408 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A299408() {
    super(0, false, p -> {
      final boolean[] seen = new boolean[p.length + 2];
      for (final int m : runs(p)) {
        seen[m] = true;
      }
      int k = 1;
      while (seen[k]) {
        ++k;
      }
      return (k & 1) == 0;
    });
  }
}
