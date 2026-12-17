package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012304 Expansion of e.g.f.: exp(arcsin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012304 extends EgfSequence {

  /** Construct the sequence. */
  public A012304() {
    super(0, "exp((asin(x)*log(1+x)))");
  }
}
