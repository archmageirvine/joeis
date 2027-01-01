package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A281668 Expansion of Sum_{p prime, i&gt;=1} x^(p^i)/(1 + x^(p^i)) * Product_{p prime, j&gt;=1} (1 + x^(p^j)).
 * @author Gregory Morse
 */
public class A281668 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A281668() {
    super(1, k -> k > 1 && Predicates.PRIME_POWER.is(k), Mark.DISTINCT);
  }
}
