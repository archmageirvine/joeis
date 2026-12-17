package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009043 Expansion of cos(sin(x))/cos(x), even terms only.
 * @author Sean A. Irvine
 */
public class A009043 extends EgfSequence {

  /** Construct the sequence. */
  public A009043() {
    super(0, 2, "cos(sin(x))/cos(x)");
  }
}
