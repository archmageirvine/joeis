package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359903 Numbers whose prime indices and prime signature have the same mean.
 * @author Gregory Morse
 */
public class A359903 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359903() {
    super(true, p -> sum(p) * runs(p).length == (long) p.length * p.length);
  }
}
