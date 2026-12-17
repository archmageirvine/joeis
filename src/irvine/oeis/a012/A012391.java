package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012391 arcsinh(tan(x)*tan(x))=2/2!*x^2+16/4!*x^4+152/6!*x^6-5504/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012391 extends EgfSequence {

  /** Construct the sequence. */
  public A012391() {
    super(0, 2, "asinh((tan(x)^2))");
  }
}
