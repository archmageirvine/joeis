package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012283 Expansion of e.g.f. arctan(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012283 extends EgfSequence {

  /** Construct the sequence. */
  public A012283() {
    super(0, "atan((sin(x)*log(1+x)))");
  }
}
