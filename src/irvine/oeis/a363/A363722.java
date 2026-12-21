package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363722 Nonprime numbers whose prime indices satisfy (mean) = (median) = (mode), assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363722 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363722() {
    super(false, p -> p.length > 1 && 2 * sum(p) == median2(p) * p.length && median2(p) == 2L * mode(p));
  }
}
