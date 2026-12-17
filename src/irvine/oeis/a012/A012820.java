package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012820 sech(sec(x)*sinh(x))=1-1/2!*x^2-11/4!*x^4-37/6!*x^6+7145/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012820 extends EgfSequence {

  /** Construct the sequence. */
  public A012820() {
    super(0, 2, "sech((sec(x)*sinh(x)))");
  }
}
