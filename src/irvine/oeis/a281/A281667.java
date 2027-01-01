package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A281667 Expansion of Sum_{i&gt;=1} mu(i)^2*x^i/(1 + x^i) * Product_{j&gt;=1} (1 + mu(j)^2*x^j), where mu() is the Moebius function (A008683).
 * @author Gregory Morse
 */
public class A281667 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A281667() {
    super(1, Predicates.SQUARE_FREE::is, Mark.DISTINCT);
  }
}
