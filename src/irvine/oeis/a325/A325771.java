package irvine.oeis.a325;

import irvine.oeis.partition.PartitionPartResidueArray;

/**
 * A325771 Rectangular array:  row n shows the number of parts in all partitions of n that are == k (mod 2), for k = 0, 1.
 * @author Gregory Morse
 */
public class A325771 extends PartitionPartResidueArray {
  /** Construct the sequence. */
  public A325771() {
    super(2);
  }
}
