package irvine.oeis.a353;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A353864 Number of rucksack partitions of n: every consecutive constant subsequence has a different sum.
 * @author Gregory Morse
 */
public class A353864 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A353864() {
    super(0, true, p -> {
      final boolean[] seen = new boolean[(int) sum(p) + 1];
      int s = 0;
      for (int i = 0; i < p.length; ++i) {
        s = i > 0 && p[i] == p[i - 1] ? s + p[i] : p[i];
        if (seen[s]) {
          return false;
        }
        seen[s] = true;
      }
      return true;
    });
  }
}
