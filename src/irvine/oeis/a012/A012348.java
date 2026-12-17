package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012348 arctanh(arcsin(x)*arcsin(x))=2/2!*x^2+8/4!*x^4+368/6!*x^6+18048/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012348 extends EgfSequence {

  /** Construct the sequence. */
  public A012348() {
    super(0, 2, "atanh((asin(x)^2))");
  }
}
