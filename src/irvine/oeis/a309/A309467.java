package irvine.oeis.a309;

import irvine.math.predicate.Predicates;
import irvine.oeis.partition.FixedPartTotals;

/**
 * A309467 Sum of the prime parts in the partitions of n into 6 parts.
 * @author Gregory Morse
 */
public class A309467 extends FixedPartTotals {

  /** Construct the sequence. */
  public A309467() {
    super(6, k -> Predicates.PRIME.is(k) ? k : 0);
  }
}
