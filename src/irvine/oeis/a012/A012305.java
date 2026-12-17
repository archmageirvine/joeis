package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012305 Expansion of e.g.f. arcsin(arcsin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012305 extends EgfSequence {

  /** Construct the sequence. */
  public A012305() {
    super(0, "asin((asin(x)*log(1+x)))");
  }
}
