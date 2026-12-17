package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296730 Expansion of e.g.f. arctanh(x*cos(x)) (odd powers only).
 *
 * E.g.f.: arctanh(x*cos(x)), odd powers
 * @author Georg Fischer
 */
public class A296730 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296730() {
    super(0, 1, 2, "atanh((x*cos(x)))");
  }
}
