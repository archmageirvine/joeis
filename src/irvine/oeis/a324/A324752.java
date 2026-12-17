package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324752 Number of strict integer partitions of n not containing 1 or any prime indices of the parts.
 * @author Gregory Morse
 */
public class A324752 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324752() {
    super(true, false, Mode.NONE);
  }
}
