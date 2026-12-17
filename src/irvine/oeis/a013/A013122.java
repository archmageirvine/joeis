package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013122 cos(tanh(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+13/4!*x^4-20/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013122 extends EgfSequence {

  /** Construct the sequence. */
  public A013122() {
    super(0, "cos((tanh(x)+log(1+x)))");
  }
}
