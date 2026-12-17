package irvine.oeis.a301;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A301942 Expansion of e.g.f. arcsin(x)/cos(x) (odd powers only).
 *
 * E.g.f.: arcsin(x)/cos(x), odd powers
 * @author Georg Fischer
 */
public class A301942 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A301942() {
    super(0, 1, 2, "asin(x)/cos(x)");
  }
}
