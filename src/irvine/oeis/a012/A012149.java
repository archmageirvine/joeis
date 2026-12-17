package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012149 sech(tan(sin(x)))=1-1/2!*x^2+1/4!*x^4+47/6!*x^6-447/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012149 extends EgfSequence {

  /** Construct the sequence. */
  public A012149() {
    super(0, 2, "sech(tan(sin(x)))");
  }
}
