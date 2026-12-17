package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012469 Expansion of e.g.f. arctan(cos(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012469 extends EgfSequence {

  /** Construct the sequence. */
  public A012469() {
    super(0, "atan((cos(x)*log(1+x)))");
  }
}
