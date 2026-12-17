package irvine.oeis.a204;

import irvine.oeis.FiniteSequence;
import irvine.oeis.base.PandigitalMultiples;

/**
 * A204045 Smallest integer m such that both m and n*m are decimal pandigital numbers (A050278).
 * @author Georg Fischer
 */
public class A204045 extends FiniteSequence {

  /** Construct the sequence. */
  public A204045() {
    super(1, FINITE, PandigitalMultiples.first());
  }
}
