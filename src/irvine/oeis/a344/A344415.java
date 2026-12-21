package irvine.oeis.a344;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A344415 Numbers whose greatest prime index is half their sum of prime indices.
 * @author Gregory Morse
 */
public class A344415 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A344415() {
    super(false, p -> sum(p) == 2L * p[0]);
  }
}
