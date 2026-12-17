package irvine.oeis.a204;

import irvine.oeis.FiniteSequence;
import irvine.oeis.base.PandigitalMultiples;

/**
 * A204058 Largest integer m such that both m and n*m are decimal pandigital numbers (A050278).
 * @author Georg Fischer
 */
public class A204058 extends FiniteSequence {

  /** Construct the sequence. */
  public A204058() {
    super(1, FINITE, PandigitalMultiples.last());
  }
}
