package irvine.oeis.a302;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A302543 Expansion of e.g.f. arctanh(x)/cos(x) (odd powers only).
 *
 * E.g.f.: arctanh(x)/cos(x), odd powers
 * @author Georg Fischer
 */
public class A302543 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A302543() {
    super(0, 1, 2, "atanh(x)/cos(x)");
  }
}
