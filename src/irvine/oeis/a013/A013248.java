package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013248 Expansion of e.g.f. tan(log(x+1) - arctan(x)).
 * @author Sean A. Irvine
 */
public class A013248 extends EgfSequence {

  /** Construct the sequence. */
  public A013248() {
    super(0, "tan((log(1+x)-atan(x)))");
  }
}
