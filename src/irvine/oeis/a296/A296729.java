package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296729 Expansion of e.g.f. arcsin(x*cosh(x)) (odd powers only).
 *
 * E.g.f.: arcsin(x*cosh(x)), odd powers
 * @author Georg Fischer
 */
public class A296729 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296729() {
    super(0, 1, 2, "asin((x*cosh(x)))");
  }
}
