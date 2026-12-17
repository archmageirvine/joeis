package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296680 Expansion of e.g.f. arcsin(arctanh(x)) (odd powers only).
 *
 * E.g.f.: arcsin(arctanh(x)), odd powers
 * @author Georg Fischer
 */
public class A296680 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296680() {
    super(0, 1, 2, "asin(atanh(x))");
  }
}
