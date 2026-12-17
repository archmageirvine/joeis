package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012574 Expansion of e.g.f.: arcsin(arcsinh(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012574 extends EgfSequence {

  /** Construct the sequence. */
  public A012574() {
    super(0, "asin((asinh(x)*log(1+x)))");
  }
}
