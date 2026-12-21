package irvine.oeis.a361;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A361855 Numbers &gt; 1 whose prime indices satisfy (maximum) * (length) = 2*(sum).
 * @author Gregory Morse
 */
public class A361855 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A361855() {
    super(false, p -> (long) p[0] * p.length == 2 * sum(p));
  }
}
