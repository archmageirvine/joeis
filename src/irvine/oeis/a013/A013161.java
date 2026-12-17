package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013161 Expansion of e.g.f. sinh(arctanh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013161 extends EgfSequence {

  /** Construct the sequence. */
  public A013161() {
    super(0, "sinh((atanh(x)+log(1+x)))");
  }
}
