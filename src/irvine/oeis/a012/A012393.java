package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012393 Expansion of e.g.f. arctanh(tan(x)*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012393 extends EgfSequence {

  /** Construct the sequence. */
  public A012393() {
    super(0, 2, "atanh(tan(x)^2)");
  }
}
