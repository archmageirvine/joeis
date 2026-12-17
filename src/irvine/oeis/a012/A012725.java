package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012725 Expansion of e.g.f. exp(arctanh(x)*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012725 extends EgfSequence {

  /** Construct the sequence. */
  public A012725() {
    super(0, 2, "exp((atanh(x)*tan(x)))");
  }
}
