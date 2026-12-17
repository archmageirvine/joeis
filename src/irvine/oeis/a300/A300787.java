package irvine.oeis.a300;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A300787 Number of integer partitions of n in which the even parts appear as often at even positions as at odd positions.
 * @author Gregory Morse
 */
public class A300787 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A300787() {
    super(0, true, p -> {
      int balance = 0;
      for (int k = 0; k < p.length; ++k) {
        if ((p[k] & 1) == 0) {
          balance += (k & 1) == 0 ? 1 : -1;
        }
      }
      return balance == 0;
    });
  }
}
