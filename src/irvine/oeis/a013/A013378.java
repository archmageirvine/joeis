package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013378 cos(sin(x)-arcsinh(x)) = 1-8064/10!*x^10 + 1419264/12!*x^12 ...
 * @author Sean A. Irvine
 */
public class A013378 extends EgfSequence {

  /** Construct the sequence. */
  public A013378() {
    super(0, 2, "cos((sin(x)-asinh(x)))");
  }
}
