package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012562 arctanh(sinh(x)*arctan(x)) = 2/2!*x^2 - 4/4!*x^4 + 350/6!*x^6 - 11240/8!*x^8 + ...
 * @author Sean A. Irvine
 */
public class A012562 extends EgfSequence {

  /** Construct the sequence. */
  public A012562() {
    super(0, 2, "atanh((sinh(x)*atan(x)))");
  }
}
