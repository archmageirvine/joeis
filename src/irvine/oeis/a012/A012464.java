package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012464 arctanh(arctan(x)*arctan(x))=2/2!*x^2-16/4!*x^4+608/6!*x^6-43776/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012464 extends EgfSequence {

  /** Construct the sequence. */
  public A012464() {
    super(0, 2, "atanh((atan(x)^2))");
  }
}
