package irvine.oeis.a362;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A362980 Numbers whose multiset of prime factors (with multiplicity) has different median from maximum.
 * @author Gregory Morse
 */
public class A362980 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A362980() {
    super(false, p -> p[0] != p[p.length / 2]);
  }
}
