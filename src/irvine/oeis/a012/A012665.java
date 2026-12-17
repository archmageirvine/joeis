package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012665 exp(tanh(x)*arcsin(x))=1+2/2!*x^2+8/4!*x^4+110/6!*x^6+4552/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012665 extends EgfSequence {

  /** Construct the sequence. */
  public A012665() {
    super(0, 2, "exp((tanh(x)*asin(x)))");
  }
}
