package irvine.oeis.a392;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A392707 Numbers whose prime indices have strictly increasing 0-based partial alternating sums.
 * @author Gregory Morse
 */
public class A392707 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A392707() {
    super(true, p -> increasing(p, 0, 0, true));
  }
}
