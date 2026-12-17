package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009064 Expansion of e.g.f. cos(sinh(x)/cos(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009064 extends EgfSequence {

  /** Construct the sequence. */
  public A009064() {
    super(0, 2, "cos((sinh(x)/cos(x)))");
  }
}
