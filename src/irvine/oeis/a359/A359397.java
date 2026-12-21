package irvine.oeis.a359;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A359397 Squarefree numbers with weakly decreasing first differences of 0-prepended prime indices.
 * @author Gregory Morse
 */
public class A359397 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A359397() {
    super(true, p -> distinct(p) && ordered(differences(p, true), false, false));
  }
}
