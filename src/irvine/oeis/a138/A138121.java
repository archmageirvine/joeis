package irvine.oeis.a138;

import irvine.oeis.triangle.LastPartitionListing;

/**
 * A138121 Triangle read by rows in which row n lists the partitions of n that do not contain 1 as a part in juxtaposed reverse-lexicographical order followed by A000041(n-1) 1's.
 * @author Gregory Morse
 */
public class A138121 extends LastPartitionListing {

  /** Construct the sequence. */
  public A138121() {
    super(Order.REVERSE_LEXICOGRAPHIC);
  }
}
