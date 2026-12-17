package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013126 cosh(tanh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+19/4!*x^4-140/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013126 extends EgfSequence {

  /** Construct the sequence. */
  public A013126() {
    super(0, "cosh((tanh(x)+log(1+x)))");
  }
}
