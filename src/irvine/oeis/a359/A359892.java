package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359892 Members of A026424 (numbers with an odd number of prime factors) whose prime indices do not have the same mean as median.
 * @author Gregory Morse
 */
public class A359892 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359892() {
    super(false, p -> (p.length & 1) != 0 && 2 * sum(p) != median2(p) * p.length);
  }
}
