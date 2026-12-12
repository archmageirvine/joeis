package irvine.oeis.a322;

import irvine.oeis.DivisorSetPartitions;
import irvine.oeis.FilterNumberSequence;

/**
 * A322658 Integers whose set of proper divisors, excluding 1, can be partitioned into two nonempty subsets having equal sum.
 * @author Gregory Morse
 */
public class A322658 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A322658() {
    super(1, n -> DivisorSetPartitions.withoutUnit(n, true));
  }
}
