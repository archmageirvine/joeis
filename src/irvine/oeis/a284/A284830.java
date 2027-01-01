package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A284830 Expansion of Sum_{i&gt;=1} x^(i^2)/(1 - x^(i^2)) * Product_{j&gt;=i} 1/(1 - x^(j^2)).
 * @author Gregory Morse
 */
public class A284830 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A284830() {
    super(1, Predicates.SQUARE::is, Mark.SMALLEST);
  }
}
