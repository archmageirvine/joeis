package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012692 sech(tanh(x)*cos(x))=1-1/2!*x^2+25/4!*x^4-1057/6!*x^6+81905/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012692 extends EgfSequence {

  /** Construct the sequence. */
  public A012692() {
    super(0, 2, "sech((tanh(x)*cos(x)))");
  }
}
