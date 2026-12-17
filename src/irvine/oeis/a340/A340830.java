package irvine.oeis.a340;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A340830 Number of strict integer partitions of n such that every part is a multiple of the number of parts.
 * @author Gregory Morse
 */
public class A340830 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A340830() {
    super(1, false, p -> {
      if (!strict(p)) {
        return false;
      }
      for (final int v : p) {
        if (v % p.length != 0) {
          return false;
        }
      }
      return true;
    });
  }
}
