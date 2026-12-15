package irvine.oeis.a352;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A352143
 * @author Gregory Morse
 */
public class A352143 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A352143() {
    super(true, p -> even(p) == 0 && evenDual(p) == 0);
  }
}
