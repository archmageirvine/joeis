package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012773 exp(cosh(x)*arctanh(x)) = 1+x+1/2!*x^2+6/3!*x^3+21/4!*x^4+100/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012773 extends EgfSequence {

  /** Construct the sequence. */
  public A012773() {
    super(0, "exp((cosh(x)*atanh(x)))");
  }
}
