package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedPartTotals;

/**
 * A281669 Expansion of Sum_{i&gt;=1} x^(i^3)/(1 + x^(i^3)) * Product_{j&gt;=1} (1 + x^(j^3)).
 * @author Gregory Morse
 */
public class A281669 extends RestrictedPartTotals {

  /** Construct the sequence. */
  public A281669() {
    super(1, Predicates.CUBE::is, Mark.DISTINCT);
  }
}
