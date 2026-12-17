package irvine.oeis.a272;

import irvine.oeis.gf.EgfSequence;

/**
 * A272158 Expansion of e.g.f.: (sin(x) + sin(4*x)) / sin(5*x), even-indexed terms only.
 * @author Georg Fischer
 */
public class A272158 extends EgfSequence {

  /** Construct the sequence. */
  public A272158() {
    super(0, 2, "cos(3*x/2)/cos(5*x/2)");
  }
}
