package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012273 Expansion of e.g.f.: sec(log(x+1)*log(x+1)) = 1 + (12/4!)*x^4 - (120/5!)*x^5 + (1020/6!)*x^6 ...
 * @author Sean A. Irvine
 */
public class A012273 extends EgfSequence {

  /** Construct the sequence. */
  public A012273() {
    super(0, "sec((log(1+x)^2))");
  }
}
