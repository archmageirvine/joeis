package irvine.oeis.a360;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A360680 Numbers for which the prime signature has the same mean as the first differences of 0-prepended prime indices.
 * @author Gregory Morse
 */
public class A360680 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360680() {
    super(true, p -> (long) p.length * p.length == (long) p[0] * runs(p).length);
  }
}
