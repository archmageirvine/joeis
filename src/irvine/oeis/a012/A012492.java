package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012492 sech(cos(x)*arcsin(x))=1-1/2!*x^2+13/4!*x^4-325/6!*x^6+14873/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012492 extends EgfSequence {

  /** Construct the sequence. */
  public A012492() {
    super(0, 2, "sech((cos(x)*asin(x)))");
  }
}
