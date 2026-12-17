package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012084 cosh(arcsin(tan(x)))=1+1/2!*x^2+13/4!*x^4+421/6!*x^6+26713/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012084 extends EgfSequence {

  /** Construct the sequence. */
  public A012084() {
    super(0, 2, "cosh(asin(tan(x)))");
  }
}
