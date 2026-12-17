package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009068 Expansion of e.g.f. cos(tan(tan(x))), even terms only.
 * @author Sean A. Irvine
 */
public class A009068 extends EgfSequence {

  /** Construct the sequence. */
  public A009068() {
    super(0, 2, "cos(tan(tan(x)))");
  }
}
