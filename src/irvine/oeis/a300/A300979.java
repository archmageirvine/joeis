package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.EqualStatisticPartitions;

/**
 * A300979 Number of partitions of n into parts having the same number of distinct prime divisors as n.
 * @author Gregory Morse
 */
public class A300979 extends EqualStatisticPartitions {

  /** Construct the sequence. */
  public A300979() {
    super(Functions.OMEGA::i, false);
  }
}
