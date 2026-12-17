package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012664 arcsinh(tanh(x)*sin(x))=2/2!*x^2-12/4!*x^4+22/6!*x^6+6888/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012664 extends EgfSequence {

  /** Construct the sequence. */
  public A012664() {
    super(0, 2, "asinh((tanh(x)*sin(x)))");
  }
}
