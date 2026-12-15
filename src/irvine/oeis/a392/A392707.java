package irvine.oeis.a392;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A392707
 * @author Gregory Morse
 */
public class A392707 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A392707() {
    super(true, p -> increasing(p, 0, 0, true));
  }
}
