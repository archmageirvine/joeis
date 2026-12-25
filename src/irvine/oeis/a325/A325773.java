package irvine.oeis.a325;

import irvine.oeis.partition.PartitionPartResidueArray;

/**
 * A325773 Rectangular array:  row n shows the number of parts in all partitions of n that are == k (mod 4), for k = 0, 1, 2, 3.
 * @author Gregory Morse
 */
public class A325773 extends PartitionPartResidueArray {
  /** Construct the sequence. */
  public A325773() {
    super(4);
  }
}
