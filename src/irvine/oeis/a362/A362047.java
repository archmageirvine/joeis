package irvine.oeis.a362;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A362047 Numbers whose prime indices satisfy: (maximum) - (minimum) = (mean).
 * @author Gregory Morse
 */
public class A362047 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A362047() {
    super(false, p -> (long) (p[0] - p[p.length - 1]) * p.length == sum(p));
  }
}
