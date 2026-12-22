package irvine.oeis.a287;

import irvine.oeis.RecentBlockPartitions;

/**
 * A287673 Number of set partitions of [n] such that j is member of block b only if b = 1 or at least one of j-1, ..., j-10 is member of a block &gt;= b-1.
 * @author Gregory Morse
 */
public class A287673 extends RecentBlockPartitions {

  /** Construct the sequence. */
  public A287673() {
    super(10);
  }
}
