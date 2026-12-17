package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012649 sin(arcsinh(x)*arcsinh(x))=2/2!*x^2-8/4!*x^4+8/6!*x^6+2112/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012649 extends EgfSequence {

  /** Construct the sequence. */
  public A012649() {
    super(0, 2, "sin((asinh(x)^2))");
  }
}
