package irvine.oeis.a356;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A356737 Number of integer partitions of n into odd parts covering an interval of odd numbers.
 * @author Gregory Morse
 */
public class A356737 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A356737() {
    super(0, true, p -> {
      int prev = p[0];
      for (final int v : p) {
        if ((v & 1) == 0 || prev - v > 2) {
          return false;
        }
        prev = v;
      }
      return true;
    });
  }
}
