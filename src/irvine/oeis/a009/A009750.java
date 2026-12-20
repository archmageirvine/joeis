package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009750 Expansion of e.g.f. tan(x)*tan(tan(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009750 extends EgfSequence {

  /** Construct the sequence. */
  public A009750() {
    super(0, 2, "tan(x)*tan(tan(x))");
  }
}
