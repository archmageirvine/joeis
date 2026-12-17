package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363721 Number of odd-length integer partitions of n satisfying (mean) = (median) = (mode), assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363721 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363721() {
    super(1, false, p -> (p.length & 1) != 0 && mode(p) == p[p.length / 2] && centered(p));
  }
}
