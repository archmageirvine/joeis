package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009752 Expansion of e.g.f. tan(x)*x (even powers only).
 * @author Sean A. Irvine
 */
public class A009752 extends EgfSequence {

  /** Construct the sequence. */
  public A009752() {
    super(0, 2, "tan(x)*x");
  }
}
