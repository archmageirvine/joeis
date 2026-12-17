package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013567 E.g.f. sech(log(x+1)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013567 extends EgfSequence {

  /** Construct the sequence. */
  public A013567() {
    super(0, "sech((log(1+x)/exp(x)))");
  }
}
