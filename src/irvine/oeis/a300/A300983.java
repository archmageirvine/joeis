package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.EqualStatisticPartitions;

/**
 * A300983 Number of partitions of n into distinct parts having the same number of prime divisors (counted with multiplicity) as n.
 * multiplicity) as n.
 * @author Gregory Morse
 */
public class A300983 extends EqualStatisticPartitions {

  /** Construct the sequence. */
  public A300983() {
    super(Functions.BIG_OMEGA::i, true);
  }
}
