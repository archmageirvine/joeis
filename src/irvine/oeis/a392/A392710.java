package irvine.oeis.a392;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A392710 Numbers whose prime indices are the first sums of some finite weakly increasing sequence of integers &gt; 1.
 * @author Gregory Morse
 */
public class A392710 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A392710() {
    super(true, p -> possible(p, 2));
  }
}
