package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012959 sech(tan(x)+arcsin(x))=1-4/2!*x^2+56/4!*x^4-1894/6!*x^6+120872/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012959 extends EgfSequence {

  /** Construct the sequence. */
  public A012959() {
    super(0, 2, "sech((tan(x)+asin(x)))");
  }
}
