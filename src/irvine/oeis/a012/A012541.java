package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012541 arctanh(sinh(x)*arcsin(x))=2/2!*x^2+8/4!*x^4+320/6!*x^6+15808/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012541 extends EgfSequence {

  /** Construct the sequence. */
  public A012541() {
    super(0, 2, "atanh((sinh(x)*asin(x)))");
  }
}
