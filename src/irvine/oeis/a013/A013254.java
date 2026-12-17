package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013254 Expansion of e.g.f. arctanh(log(x+1) - arctan(x)).
 * @author Sean A. Irvine
 */
public class A013254 extends EgfSequence {

  /** Construct the sequence. */
  public A013254() {
    super(0, "atanh((log(1+x)-atan(x)))");
  }
}
