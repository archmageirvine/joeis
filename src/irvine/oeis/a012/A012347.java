package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012347 tanh(arcsin(x)*arcsin(x))=2/2!*x^2+8/4!*x^4-112/6!*x^6-8832/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012347 extends EgfSequence {

  /** Construct the sequence. */
  public A012347() {
    super(0, 2, "tanh((asin(x)^2))");
  }
}
