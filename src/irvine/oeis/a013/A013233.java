package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013233 Expansion of e.g.f.: sech(log(x+1)-arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013233 extends EgfSequence {

  /** Construct the sequence. */
  public A013233() {
    super(0, "sech((log(1+x)-asin(x)))");
  }
}
