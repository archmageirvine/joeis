package irvine.oeis.a298;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A298423 Number of integer partitions of n such that the predecessor of each part is divisible by the number of parts.
 * @author Gregory Morse
 */
public class A298423 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A298423() {
    super(0, true, p -> {
      for (final int v : p) {
        if ((v - 1) % p.length != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
