package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012996 sech(arctan(x)+arcsin(x))=1-4/2!*x^2+88/4!*x^4-5110/6!*x^6...
 * @author Sean A. Irvine
 */
public class A012996 extends EgfSequence {

  /** Construct the sequence. */
  public A012996() {
    super(0, 2, "sech((atan(x)+asin(x)))");
  }
}
