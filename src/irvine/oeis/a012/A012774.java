package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012774 Expansion of e.g.f. arcsin(sec(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012774 extends EgfSequence {

  /** Construct the sequence. */
  public A012774() {
    super(0, "asin((sec(x)*log(1+x)))");
  }
}
