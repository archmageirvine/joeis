package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012355 Expansion of e.g.f. sinh(tan(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012355 extends EgfSequence {

  /** Construct the sequence. */
  public A012355() {
    super(0, "sinh((tan(x)*log(1+x)))");
  }
}
