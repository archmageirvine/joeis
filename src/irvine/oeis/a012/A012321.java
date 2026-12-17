package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012321 Expansion of e.g.f. sinh(arcsin(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012321 extends EgfSequence {

  /** Construct the sequence. */
  public A012321() {
    super(0, "sinh((asin(x)*exp(x)))");
  }
}
