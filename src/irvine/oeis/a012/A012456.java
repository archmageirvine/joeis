package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012456 exp((arctan(x))^2)=1+2/2!*x^2-4/4!*x^4+8/6!*x^6+912/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012456 extends EgfSequence {

  /** Construct the sequence. */
  public A012456() {
    super(0, 2, "exp((atan(x)^2))");
  }
}
