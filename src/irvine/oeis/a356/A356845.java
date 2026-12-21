package irvine.oeis.a356;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A356845 Odd numbers with gapless prime indices.
 * @author Gregory Morse
 */
public class A356845 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A356845() {
    super(true, p -> p[p.length - 1] > 1 && runs(p).length == p[0] - p[p.length - 1] + 1);
  }
}
