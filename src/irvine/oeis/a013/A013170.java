package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013170 Expansion of e.g.f.: exp(arctanh(x)+arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013170 extends EgfSequence {

  /** Construct the sequence. */
  public A013170() {
    super(0, "exp((atanh(x)+asin(x)))");
  }
}
