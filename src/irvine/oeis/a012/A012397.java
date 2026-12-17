package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012397 Expansion of e.g.f. sin(arctan(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012397 extends EgfSequence {

  /** Construct the sequence. */
  public A012397() {
    super(0, "sin((atan(x)*log(1+x)))");
  }
}
