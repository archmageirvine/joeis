package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359889 Numbers that are 1 or whose prime indices have the same mean as median.
 * @author Gregory Morse
 */
public class A359889 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359889() {
    super(true, p -> 2 * sum(p) == median2(p) * p.length);
  }
}
