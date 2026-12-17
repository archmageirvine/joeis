package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324750 Number of strict integer partitions of n not containing 1 or any part whose prime indices all belong to the partition.
 * @author Gregory Morse
 */
public class A324750 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324750() {
    super(true, false, Mode.MISSING);
  }
}
