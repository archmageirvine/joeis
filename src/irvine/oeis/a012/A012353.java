package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012353 Expansion of e.g.f. arcsin(tan(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012353 extends EgfSequence {

  /** Construct the sequence. */
  public A012353() {
    super(0, "asin((tan(x)*log(1+x)))");
  }
}
