package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324751 Number of strict integer partitions of n containing no prime indices of the parts.
 * @author Gregory Morse
 */
public class A324751 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324751() {
    super(true, true, Mode.NONE);
  }
}
