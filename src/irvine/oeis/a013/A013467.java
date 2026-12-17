package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013467 Expansion of e.g.f. -log(cos(x) - log(x+1)).
 * @author Sean A. Irvine
 */
public class A013467 extends EgfSequence {

  /** Construct the sequence. */
  public A013467() {
    super(0, "-log((cos(x)-log(1+x)))");
  }
}
