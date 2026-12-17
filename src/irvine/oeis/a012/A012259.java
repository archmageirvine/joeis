package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012259 Expansion of e.g.f. exp(arctanh(tan(x))).
 * @author Sean A. Irvine
 */
public class A012259 extends EgfSequence {

  /** Construct the sequence. */
  public A012259() {
    super(0, "exp(atanh(tan(x)))");
  }
}
