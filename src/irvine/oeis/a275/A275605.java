package irvine.oeis.a275;

import irvine.oeis.RecentBlockPartitions;

/**
 * A275605 Number of set partitions of [n] such that j is member of block b only if b = 1 or at least one of j-1, j-2 is member of a block &gt;= b-1.
 * @author Gregory Morse
 */
public class A275605 extends RecentBlockPartitions {

  /** Construct the sequence. */
  public A275605() {
    super(2);
  }
}
