package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012018 sech(sin(tan(x)))=1-1/2!*x^2+1/4!*x^4+47/6!*x^6+897/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012018 extends EgfSequence {

  /** Construct the sequence. */
  public A012018() {
    super(0, 2, "sech(sin(tan(x)))");
  }
}
