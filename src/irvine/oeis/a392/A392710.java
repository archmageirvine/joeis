package irvine.oeis.a392;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A392710
 * @author Gregory Morse
 */
public class A392710 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A392710() {
    super(true, p -> possible(p, 2));
  }
}
