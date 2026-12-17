package irvine.oeis.a340;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A340693 Number of integer partitions of n where each part is a divisor of the number of parts.
 * @author Gregory Morse
 */
public class A340693 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A340693() {
    super(0, true, p -> {
      for (final int v : p) {
        if (p.length % v != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
