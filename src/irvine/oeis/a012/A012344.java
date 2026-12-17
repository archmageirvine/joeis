package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012344 cos(arcsin(x)*arcsin(x))=1-12/4!*x^4-240/6!*x^6-7728/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012344 extends EgfSequence {

  /** Construct the sequence. */
  public A012344() {
    super(0, 2, "cos((asin(x)^2))");
  }
}
