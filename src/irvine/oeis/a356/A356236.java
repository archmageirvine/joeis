package irvine.oeis.a356;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A356236 Number of integer partitions of n with a neighborless part.
 * @author Gregory Morse
 */
public class A356236 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A356236() {
    super(0, false, p -> {
      for (int i = 0; i < p.length; ) {
        final int start = i++;
        while (i < p.length && p[i] == p[start]) {
          ++i;
        }
        if ((start == 0 || p[start - 1] - p[start] > 1) && (i == p.length || p[start] - p[i] > 1)) {
          return true;
        }
      }
      return false;
    });
  }
}
