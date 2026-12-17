package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013016 Expansion of e.g.f. tan(sinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013016 extends EgfSequence {

  /** Construct the sequence. */
  public A013016() {
    super(0, "tan((sinh(x)+log(1+x)))");
  }
}
