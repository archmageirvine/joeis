package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012965 Expansion of e.g.f. sinh(arctan(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012965 extends EgfSequence {

  /** Construct the sequence. */
  public A012965() {
    super(0, "sinh((atan(x)+log(1+x)))");
  }
}
