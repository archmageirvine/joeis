package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012792 cosh(sec(x)*arcsin(x))=1+1/2!*x^2+17/4!*x^4+505/6!*x^6+25153/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012792 extends EgfSequence {

  /** Construct the sequence. */
  public A012792() {
    super(0, 2, "cosh((sec(x)*asin(x)))");
  }
}
