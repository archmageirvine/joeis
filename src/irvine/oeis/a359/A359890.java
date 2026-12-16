package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359890 Numbers whose prime indices do not have the same mean as median.
 * @author Gregory Morse
 */
public class A359890 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359890() {
    super(false, p -> 2 * sum(p) != median2(p) * p.length);
  }
}
