package irvine.oeis.a356;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A356235 Number of integer partitions of n with a neighborless singleton.
 * @author Gregory Morse
 */
public class A356235 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A356235() {
    super(0, false, p -> {
      for (int i = 0; i < p.length; ++i) {
        if ((i == 0 || p[i - 1] - p[i] > 1) && (i + 1 == p.length || p[i] - p[i + 1] > 1)) {
          return true;
        }
      }
      return false;
    });
  }
}
