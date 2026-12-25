package irvine.oeis.a325;

import irvine.oeis.partition.PartitionPartResidueArray;

/**
 * A325772 Rectangular array:  row n shows the number of parts in all partitions of n that are == k (mod 3), for k = 0, 1, 2.
 * @author Gregory Morse
 */
public class A325772 extends PartitionPartResidueArray {
  /** Construct the sequence. */
  public A325772() {
    super(3);
  }
}
