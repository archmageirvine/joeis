package irvine.oeis.a302;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A302444 Expansion of e.g.f. arcsinh(x)/cos(x) (odd powers only).
 *
 * E.g.f.: arcsinh(x)/cos(x), odd powers
 * @author Georg Fischer
 */
public class A302444 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A302444() {
    super(0, 1, 2, "asinh(x)/cos(x)");
  }
}
