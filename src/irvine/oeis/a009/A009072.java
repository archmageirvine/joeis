package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009072 Expansion of e.g.f. cos(tan(x))/cos(x), even-indexed terms only.
 * @author Sean A. Irvine
 */
public class A009072 extends EgfSequence {

  /** Construct the sequence. */
  public A009072() {
    super(0, 2, "cos(tan(x))/cos(x)");
  }
}
