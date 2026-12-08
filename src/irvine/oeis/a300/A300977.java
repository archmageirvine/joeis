package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.EqualStatisticPartitions;

/**
 * A300977 Number of partitions of n into parts having the same number of divisors as n.
 * @author Gregory Morse
 */
public class A300977 extends EqualStatisticPartitions {

  /** Construct the sequence. */
  public A300977() {
    super(Functions.SIGMA0::i, false);
  }
}
