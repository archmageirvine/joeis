package irvine.oeis.a296;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A296464 Expansion of e.g.f. arcsin(arcsin(x)) (odd powers only).
 *
 * E.g.f.: arcsin(arcsin(x)), odd powers
 * @author Georg Fischer
 */
public class A296464 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A296464() {
    super(0, 1, 2, "asin(asin(x))");
  }
}
