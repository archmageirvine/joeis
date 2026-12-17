package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012479 sech(cos(x)*sin(x))=1-1/2!*x^2+21/4!*x^4-717/6!*x^6+46025/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012479 extends EgfSequence {

  /** Construct the sequence. */
  public A012479() {
    super(0, 2, "sech((cos(x)*sin(x)))");
  }
}
