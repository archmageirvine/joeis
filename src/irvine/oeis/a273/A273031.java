package irvine.oeis.a273;

import irvine.oeis.gf.EgfSequence;

/**
 * A273031 Expansion of e.g.f.: (sin(x) + sin(6*x)) / sin(7*x), even-indexed terms only.
 * @author Georg Fischer
 */
public class A273031 extends EgfSequence {

  /** Construct the sequence. */
  public A273031() {
    super(0, 2, "cos(5*x/2)/cos(7*x/2)");
  }
}
