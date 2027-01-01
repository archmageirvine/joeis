package irvine.oeis.a362;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A362621 One and numbers whose multiset of prime factors (with multiplicity) has the same median as maximum.
 * @author Gregory Morse
 */
public class A362621 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A362621() {
    super(true, p -> p[0] == p[p.length / 2]);
  }
}
