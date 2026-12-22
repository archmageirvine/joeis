package irvine.oeis.a214;

import irvine.oeis.ProperPartitionSum;

/**
 * A214952 a(n) is the sum over all proper integer partitions with distinct parts of n of the previous terms.
 * @author Gregory Morse
 */
public class A214952 extends ProperPartitionSum {

  /** Construct the sequence. */
  public A214952() {
    super(true);
  }
}
