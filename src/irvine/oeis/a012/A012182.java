package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012182 cosh(tan(arctanh(x)))=1+1/2!*x^2+17/4!*x^4+721/6!*x^6+56545/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012182 extends EgfSequence {

  /** Construct the sequence. */
  public A012182() {
    super(0, 2, "cosh(tan(atanh(x)))");
  }
}
