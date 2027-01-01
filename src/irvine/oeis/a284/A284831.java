package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A284831 Expansion of Sum_{i&gt;=1} x^(i^3)/(1 - x^(i^3)) * Product_{j&gt;=i} 1/(1 - x^(j^3)).
 * @author Gregory Morse
 */
public class A284831 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A284831() {
    super(1, Predicates.CUBE::is, Mark.SMALLEST);
  }
}
