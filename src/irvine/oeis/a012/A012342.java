package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012342 tan(arcsin(x)*arcsin(x))=2/2!*x^2+8/4!*x^4+368/6!*x^6+18048/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012342 extends EgfSequence {

  /** Construct the sequence. */
  public A012342() {
    super(0, 2, "tan((asin(x)^2))");
  }
}
