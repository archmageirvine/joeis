package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012902 Expansion of e.g.f. arctan(arcsin(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A012902 extends EgfSequence {

  /** Construct the sequence. */
  public A012902() {
    super(0, "atan((asin(x)+log(1+x)))");
  }
}
