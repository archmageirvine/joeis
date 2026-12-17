package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324748 Number of strict integer partitions of n containing all prime indices of the parts.
 * @author Gregory Morse
 */
public class A324748 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324748() {
    super(true, true, Mode.ALL);
  }
}
