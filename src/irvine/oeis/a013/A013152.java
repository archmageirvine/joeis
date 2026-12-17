package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013152 E.g.f.: log(tanh(x)+cos(x))=x-2/2!*x^2+3/3!*x^3-12/4!*x^4+65/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013152 extends EgfSequence {

  /** Construct the sequence. */
  public A013152() {
    super(0, "log((tanh(x)+cos(x)))");
  }
}
