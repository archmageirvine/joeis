package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012383 arctanh(tan(x)*arcsin(x))=2/2!*x^2+12/4!*x^4+430/6!*x^6+26040/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012383 extends EgfSequence {

  /** Construct the sequence. */
  public A012383() {
    super(0, 2, "atanh((tan(x)*asin(x)))");
  }
}
