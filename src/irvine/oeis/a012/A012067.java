package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012067 cos(arcsin(arcsin(x)))=1-1/2!*x^2-7/4!*x^4-169/6!*x^6-8751/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012067 extends EgfSequence {

  /** Construct the sequence. */
  public A012067() {
    super(0, 2, "cos(asin(asin(x)))");
  }
}
