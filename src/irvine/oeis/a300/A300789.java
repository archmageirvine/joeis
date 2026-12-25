package irvine.oeis.a300;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A300789 Heinz numbers of integer partitions whose Young diagram can be tiled by dominos.
 * @author Gregory Morse
 */
public class A300789 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A300789() {
    super(true, A300789::tileable);
  }

  private static boolean tileable(final int[] p) {
    // A partition has empty 2-core exactly when its checkerboard colors balance.
    int balance = 0;
    for (int k = 0; k < p.length; ++k) {
      if ((p[k] & 1) != 0) {
        balance += (k & 1) == 0 ? 1 : -1;
      }
    }
    return balance == 0;
  }
}
