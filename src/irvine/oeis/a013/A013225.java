package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013225 Expansion of e.g.f. arctan(log(x+1) - arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013225 extends EgfSequence {

  /** Construct the sequence. */
  public A013225() {
    super(0, "atan((log(1+x)-asin(x)))");
  }
}
