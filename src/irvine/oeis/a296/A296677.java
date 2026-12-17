package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296677 Expansion of e.g.f. arctan(arcsin(x)) (odd powers only).
 *
 * E.g.f.: arctan(arcsin(x)), odd powers
 * @author Georg Fischer
 */
public class A296677 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296677() {
    super(0, 1, 2, "atan(asin(x))");
  }
}
