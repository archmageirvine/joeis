package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A284829 Expansion of Sum_{i&gt;=1} mu(i)^2*x^i/(1 - x^i) * Product_{j&gt;=i} 1/(1 - mu(j)^2*x^j), where mu() is the Moebius function (A008683).
 * @author Gregory Morse
 */
public class A284829 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A284829() {
    super(1, Predicates.SQUARE_FREE::is, Mark.SMALLEST);
  }
}
