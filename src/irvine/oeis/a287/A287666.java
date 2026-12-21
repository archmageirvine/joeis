package irvine.oeis.a287;

import irvine.oeis.RecentBlockPartitions;

/**
 * A287666 Number of set partitions of [n] such that j is member of block b only if b = 1 or at least one of j-1, ..., j-3 is member of a block &gt;= b-1.
 * @author Gregory Morse
 */
public class A287666 extends RecentBlockPartitions {

  /** Construct the sequence. */
  public A287666() {
    super(3);
  }
}
