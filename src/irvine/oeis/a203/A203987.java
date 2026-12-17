package irvine.oeis.a203;

import irvine.oeis.FiniteSequence;
import irvine.oeis.base.PandigitalMultiples;

/**
 * A203987 Number of integers m such that both m and n*m are decimal pandigital numbers (A050278).
 * @author Georg Fischer
 */
public class A203987 extends FiniteSequence {

  /** Construct the sequence. */
  public A203987() {
    super(1, FINITE, PandigitalMultiples.counts());
  }
}
