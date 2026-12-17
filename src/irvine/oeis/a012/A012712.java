package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012712 E.g.f.: tan(arctanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012712 extends EgfSequence {

  /** Construct the sequence. */
  public A012712() {
    super(0, "tan((atanh(x)*exp(x)))");
  }
}
