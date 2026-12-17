package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296728 Expansion of e.g.f. arcsin(x*cos(x)) (odd powers only).
 *
 * E.g.f.: arcsin(x*cos(x)), odd powers
 * @author Georg Fischer
 */
public class A296728 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296728() {
    super(0, 1, 2, "asin((x*cos(x)))");
  }
}
