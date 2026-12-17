package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013459 Expansion of e.g.f. exp(arctan(x) - log(x+1)).
 * @author Sean A. Irvine
 */
public class A013459 extends EgfSequence {

  /** Construct the sequence. */
  public A013459() {
    super(0, "exp((atan(x)-log(1+x)))");
  }
}
