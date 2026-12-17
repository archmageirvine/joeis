package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013014 Expansion of e.g.f. sin(sinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013014 extends EgfSequence {

  /** Construct the sequence. */
  public A013014() {
    super(0, "sin((sinh(x)+log(1+x)))");
  }
}
