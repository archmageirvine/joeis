package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009052 Expansion of e.g.f. cos(sin(x)^2), even terms only.
 * @author Sean A. Irvine
 */
public class A009052 extends EgfSequence {

  /** Construct the sequence. */
  public A009052() {
    super(0, 2, "cos((sin(x)^2))");
  }
}
