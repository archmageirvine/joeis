package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013237 Expansion of e.g.f. arctan(log(x+1) - tan(x)).
 * @author Sean A. Irvine
 */
public class A013237 extends EgfSequence {

  /** Construct the sequence. */
  public A013237() {
    super(0, "atan((log(1+x)-tan(x)))");
  }
}
