package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012341 arcsin(arcsin(x)*arcsin(x))=2/2!*x^2+8/4!*x^4+248/6!*x^6+11328/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012341 extends EgfSequence {

  /** Construct the sequence. */
  public A012341() {
    super(0, 2, "asin((asin(x)^2))");
  }
}
