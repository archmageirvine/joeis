package irvine.oeis.a322;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A322136 Numbers whose number of prime factors counted with multiplicity exceeds half their sum of prime indices by at least 1.
 * @author Gregory Morse
 */
public class A322136 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A322136() {
    super(false, p -> 2L * p.length >= sum(p) + 2);
  }
}
