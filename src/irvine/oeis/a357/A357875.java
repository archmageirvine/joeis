package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357875 Numbers whose run-sums of prime indices are weakly increasing.
 * @author Gregory Morse
 */
public class A357875 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357875() {
    super(true, p -> ordered(runSums(p), true, false));
  }
}
