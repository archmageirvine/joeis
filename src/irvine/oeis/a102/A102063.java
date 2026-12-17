package irvine.oeis.a102;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A102063 Expansion of e.g.f. tan(arctanh(x)), odd powers only.
 *
 * E.g.f.: tan(arctanh(x)), odd powers
 * @author Georg Fischer
 */
public class A102063 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A102063() {
    super(1, 1, 2, "tan(atanh(x))");
  }
}
