package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012428 arctanh(arctan(x)*sin(x))=2/2!*x^2-12/4!*x^4+430/6!*x^6-27384/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012428 extends EgfSequence {

  /** Construct the sequence. */
  public A012428() {
    super(0, 2, "atanh((atan(x)*sin(x)))");
  }
}
