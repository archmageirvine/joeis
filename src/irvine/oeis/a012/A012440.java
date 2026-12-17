package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012440 arctanh(arctan(x)*arcsin(x))=2/2!*x^2-4/4!*x^4+398/6!*x^6-10344/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012440 extends EgfSequence {

  /** Construct the sequence. */
  public A012440() {
    super(0, 2, "atanh((atan(x)*asin(x)))");
  }
}
