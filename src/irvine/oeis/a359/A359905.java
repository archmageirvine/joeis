package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359905 Numbers whose prime indices and prime signature both have integer mean.
 * @author Gregory Morse
 */
public class A359905 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359905() {
    super(false, p -> sum(p) % p.length == 0 && p.length % runs(p).length == 0);
  }
}
