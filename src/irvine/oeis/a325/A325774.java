package irvine.oeis.a325;

import irvine.oeis.partition.PartitionPartResidueArray;

/**
 * A325774 Rectangular array:  row n shows the number of parts in all partitions of n that are == k (mod 5), for k = 0, 1, 2, 3, 4.
 * @author Gregory Morse
 */
public class A325774 extends PartitionPartResidueArray {
  /** Construct the sequence. */
  public A325774() {
    super(5);
  }
}
