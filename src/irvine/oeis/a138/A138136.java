package irvine.oeis.a138;

import irvine.oeis.triangle.LastPartitionListing;

/**
 * A138136 Triangle read by rows: row n lists the parts &gt; 1 of the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A138136 extends LastPartitionListing {

  /** Construct the sequence. */
  public A138136() {
    super(Order.LEXICOGRAPHIC);
  }
}
