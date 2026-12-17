package irvine.oeis.a052;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A052016 Primes with digits in descending order that differ exactly by 1.
 * @author Georg Fischer
 */
public class A052016 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A052016() {
    super(1, false, n -> spaced(n, -1) && n.isProbablePrime(), Selection.ALL);
  }
}
