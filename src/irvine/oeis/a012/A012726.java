package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012726 arctanh(arctanh(x)*tan(x))=2/2!*x^2+16/4!*x^4+560/6!*x^6+39296/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012726 extends EgfSequence {

  /** Construct the sequence. */
  public A012726() {
    super(0, 2, "atanh((atanh(x)*tan(x)))");
  }
}
