package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012261 Expansion of e.g.f. exp(arctanh(sinh(x))).
 * @author Sean A. Irvine
 */
public class A012261 extends EgfSequence {

  /** Construct the sequence. */
  public A012261() {
    super(0, "exp(atanh(sinh(x)))");
  }
}
