package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013044 exp(sinh(x)+tan(x))=1+2*x+4/2!*x^2+11/3!*x^3+40/4!*x^4+169/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013044 extends EgfSequence {

  /** Construct the sequence. */
  public A013044() {
    super(0, "exp((sinh(x)+tan(x)))");
  }
}
