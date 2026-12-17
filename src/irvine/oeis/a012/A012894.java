package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012894 tanh(sin(x)+log(x+1))=2*x-1/2!*x^2-15/3!*x^3+42/4!*x^4+397/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012894 extends EgfSequence {

  /** Construct the sequence. */
  public A012894() {
    super(0, "tanh((sin(x)+log(1+x)))");
  }
}
