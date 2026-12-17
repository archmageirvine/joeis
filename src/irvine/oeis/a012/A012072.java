package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012072 cosh(arcsin(arcsin(x)))=1+1/2!*x^2+9/4!*x^4+249/6!*x^6+14129/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012072 extends EgfSequence {

  /** Construct the sequence. */
  public A012072() {
    super(0, 2, "cosh(asin(asin(x)))");
  }
}
