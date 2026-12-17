package irvine.oeis.a052;

import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A052017 Primes with digits in ascending order that differ exactly by 1.
 * @author Georg Fischer
 */
public class A052017 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A052017() {
    super(1, true, n -> spaced(n, 1) && n.isProbablePrime(), Selection.ALL);
  }
}
