package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006229 Expansion of e.g.f. exp( tan x ).
 * @author Sean A. Irvine
 */
public class A006229 extends EgfSequence {

  /** Construct the sequence. */
  public A006229() {
    super(0, "exp(tan(x))");
  }
}
