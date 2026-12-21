package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363729 Numbers that are not a power of a prime but whose prime indices satisfy (mean) = (median) = (mode), assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363729 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363729() {
    super(false, p -> p[0] != p[p.length - 1] && 2 * sum(p) == median2(p) * p.length && median2(p) == 2L * mode(p));
  }
}
