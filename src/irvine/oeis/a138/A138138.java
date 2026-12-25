package irvine.oeis.a138;

import irvine.oeis.triangle.LastPartitionListing;

/**
 * A138138 A modular table of partitions. Triangle read by rows: row n lists the parts of the last section of the set of partitions of n.
 * @author Gregory Morse
 */
public class A138138 extends LastPartitionListing {

  /** Construct the sequence. */
  public A138138() {
    super(Order.REFLECTED);
  }
}
