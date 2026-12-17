package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012033 sech(sin(sinh(x)))=1-1/2!*x^2+5/4!*x^4-13/6!*x^6-407/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012033 extends EgfSequence {

  /** Construct the sequence. */
  public A012033() {
    super(0, 2, "sech(sin(sinh(x)))");
  }
}
