package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324757 Number of integer partitions of n not containing 1 or any prime indices of the parts.
 * @author Gregory Morse
 */
public class A324757 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324757() {
    super(false, false, Mode.NONE);
  }
}
