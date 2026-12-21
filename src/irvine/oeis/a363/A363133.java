package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363133 Numbers &gt; 1 whose prime indices satisfy 2*(minimum) = (mean).
 * @author Gregory Morse
 */
public class A363133 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363133() {
    super(false, p -> sum(p) == 2L * p[p.length - 1] * p.length);
  }
}
