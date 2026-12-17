package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012755 tan(arctanh(x)*tanh(x))=2/2!*x^2+400/6!*x^6+2688/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012755 extends EgfSequence {

  /** Construct the sequence. */
  public A012755() {
    super(0, 2, "tan((atanh(x)*tanh(x)))");
  }
}
