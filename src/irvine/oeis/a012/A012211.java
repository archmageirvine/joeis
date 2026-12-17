package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012211 sech(arctan(arctan(x)))=1-1/2!*x^2+21/4!*x^4-1149/6!*x^6+119305/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012211 extends EgfSequence {

  /** Construct the sequence. */
  public A012211() {
    super(0, 2, "sech(atan(atan(x)))");
  }
}
