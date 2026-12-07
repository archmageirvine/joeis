package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.EqualStatisticPartitions;

/**
 * A300978 Number of partitions of n into distinct parts having the same number of divisors as n.
 * @author Gregory Morse
 */
public class A300978 extends EqualStatisticPartitions {

  /** Construct the sequence. */
  public A300978() {
    super(Functions.SIGMA0::i, true);
  }
}
