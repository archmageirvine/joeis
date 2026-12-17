package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013119 E.g.f. arcsin(tanh(x)+log(x+1)) = 2*x - 1/2!*x^2 + 8/3!*x^3 - 30/4!*x^4 +- ...
 * @author Sean A. Irvine
 */
public class A013119 extends EgfSequence {

  /** Construct the sequence. */
  public A013119() {
    super(0, "asin((tanh(x)+log(1+x)))");
  }
}
