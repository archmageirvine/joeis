package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012153 sec(tan(tan(x)))=1+1/2!*x^2+21/4!*x^4+1053/6!*x^6+96905/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012153 extends EgfSequence {

  /** Construct the sequence. */
  public A012153() {
    super(0, 2, "sec(tan(tan(x)))");
  }
}
