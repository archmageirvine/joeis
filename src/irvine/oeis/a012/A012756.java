package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012756 exp(arctanh(x)*arctanh(x))=1+2/2!*x^2+28/4!*x^4+968/6!*x^6+61584/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012756 extends EgfSequence {

  /** Construct the sequence. */
  public A012756() {
    super(0, 2, "exp((atanh(x)^2))");
  }
}
