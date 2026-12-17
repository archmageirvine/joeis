package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296467 Expansion of e.g.f. arctan(arctanh(x)) (odd powers only).
 *
 * E.g.f.: arctan(arctanh(x)), odd powers
 * @author Georg Fischer
 */
public class A296467 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296467() {
    super(0, 1, 2, "atan(atanh(x))");
  }
}
