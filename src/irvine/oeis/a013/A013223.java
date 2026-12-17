package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013223 Expansion of e.g.f. arcsin(log(x+1) - arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013223 extends EgfSequence {

  /** Construct the sequence. */
  public A013223() {
    super(0, "asin((log(1+x)-asin(x)))");
  }
}
