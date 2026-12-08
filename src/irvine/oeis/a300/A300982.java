package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.EqualStatisticPartitions;

/**
 * A300982 Number of partitions of n into parts having the same number of prime divisors (counted with multiplicity) as n.
 * as n.
 * @author Gregory Morse
 */
public class A300982 extends EqualStatisticPartitions {

  /** Construct the sequence. */
  public A300982() {
    super(Functions.BIG_OMEGA::i, false);
  }
}
