package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013558 E.g.f. -log(sech(x) - log(x+1)).
 * @author Sean A. Irvine
 */
public class A013558 extends EgfSequence {

  /** Construct the sequence. */
  public A013558() {
    super(0, "-log((sech(x)-log(1+x)))");
  }
}
