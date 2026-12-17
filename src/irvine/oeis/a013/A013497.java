package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013497 Expansion of e.g.f. log(cosh(x)-log(x+1)).
 * @author Sean A. Irvine
 */
public class A013497 extends EgfSequence {

  /** Construct the sequence. */
  public A013497() {
    super(1, "log((cosh(x)-log(1+x)))");
  }
}
