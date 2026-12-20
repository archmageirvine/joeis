package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009764 Expansion of e.g.f. tan(x)^2 (even powers only).
 * @author Sean A. Irvine
 */
public class A009764 extends EgfSequence {

  /** Construct the sequence. */
  public A009764() {
    super(0, 2, "tan(x)^2");
  }
}
