package irvine.oeis.a302;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A302542 Expansion of e.g.f. arctan(x)/cos(x) (odd powers only).
 *
 * E.g.f.: arctan(x)/cos(x), odd powers
 * @author Georg Fischer
 */
public class A302542 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A302542() {
    super(0, 1, 2, "atan(x)/cos(x)");
  }
}
