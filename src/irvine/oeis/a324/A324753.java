package irvine.oeis.a324;

import irvine.oeis.PrimeIndexPartitions;

/**
 * A324753 Number of integer partitions of n containing all prime indices of their parts.
 * @author Gregory Morse
 */
public class A324753 extends PrimeIndexPartitions {

  /** Construct the sequence. */
  public A324753() {
    super(false, true, Mode.ALL);
  }
}
