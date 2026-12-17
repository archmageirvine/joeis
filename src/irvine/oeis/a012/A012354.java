package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012354 Expansion of e.g.f. tan(tan(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012354 extends EgfSequence {

  /** Construct the sequence. */
  public A012354() {
    super(0, "tan((tan(x)*log(1+x)))");
  }
}
