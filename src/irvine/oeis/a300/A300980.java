package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.EqualStatisticPartitions;

/**
 * A300980 Number of partitions of n into distinct parts having the same number of distinct prime divisors as n.
 * @author Gregory Morse
 */
public class A300980 extends EqualStatisticPartitions {

  /** Construct the sequence. */
  public A300980() {
    super(Functions.OMEGA::i, true);
  }
}
