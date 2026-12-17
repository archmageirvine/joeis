package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012463 tanh(arctan(x)*arctan(x))=2/2!*x^2-16/4!*x^4+128/6!*x^6+9984/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012463 extends EgfSequence {

  /** Construct the sequence. */
  public A012463() {
    super(0, 2, "tanh((atan(x)^2))");
  }
}
