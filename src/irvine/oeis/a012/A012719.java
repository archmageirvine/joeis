package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012719 sec(arctanh(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+37/4!*x^4+260/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012719 extends EgfSequence {

  /** Construct the sequence. */
  public A012719() {
    super(0, "sec((atanh(x)*exp(x)))");
  }
}
