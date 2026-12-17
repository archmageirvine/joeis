package irvine.oeis.a167;

import irvine.oeis.FiniteSequence;
import irvine.oeis.base.PandigitalMultiples;

/**
 * A167476 Pandigital numbers n with at least 4 nontrivial anagrams divisible by n.
 * @author Georg Fischer
 */
public class A167476 extends FiniteSequence {

  /** Construct the sequence. */
  public A167476() {
    super(1, FINITE, PandigitalMultiples.fourOrMore());
  }
}
