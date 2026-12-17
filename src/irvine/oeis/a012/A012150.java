package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012150 Expansion of e.g.f. exp(tan(arcsin(x))).
 * @author Sean A. Irvine
 */
public class A012150 extends EgfSequence {

  /** Construct the sequence. */
  public A012150() {
    super(0, "exp(tan(asin(x)))");
  }
}
