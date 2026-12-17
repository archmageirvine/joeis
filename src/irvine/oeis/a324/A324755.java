package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324755 Number of integer partitions of n not containing 1 or any part whose prime indices all belong to the partition.
 * @author Gregory Morse
 */
public class A324755 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324755() {
    super(false, false, Mode.MISSING);
  }
}
