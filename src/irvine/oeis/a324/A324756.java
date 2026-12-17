package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324756 Number of integer partitions of n containing no prime indices of the parts.
 * @author Gregory Morse
 */
public class A324756 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324756() {
    super(false, true, Mode.NONE);
  }
}
