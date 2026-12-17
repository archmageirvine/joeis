package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012962 Expansion of e.g.f. arcsin(arctan(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012962 extends EgfSequence {

  /** Construct the sequence. */
  public A012962() {
    super(0, "asin((atan(x)+log(1+x)))");
  }
}
