package irvine.oeis.a284;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A284837 Expansion of Sum_{i&gt;=1} x^(i^3)/(1 - x^(i^3)) * Product_{j=1..i} 1/(1 - x^(j^3)).
 * @author Gregory Morse
 */
public class A284837 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A284837() {
    super(1, Predicates.CUBE::is, Mark.LARGEST);
  }
}
