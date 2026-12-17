package irvine.oeis.a102;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A102058 Expansion of e.g.f. sin(arctanh(x)), odd powers only.
 *
 * E.g.f.: sin(arctanh(x)), odd powers
 * @author Georg Fischer
 */
public class A102058 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A102058() {
    super(1, 1, 2, "sin(atanh(x))");
  }
}
