package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013445 tanh(tan(x)-arctan(x)) = 4/3!*x^3 - 8/5!*x^5 + 992/7!*x^7 - 68224/9!*x^9 + ...
 * @author Sean A. Irvine
 */
public class A013445 extends EgfSequence {

  /** Construct the sequence. */
  public A013445() {
    super(3, 2, "tanh(tan(x)-atan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) - 3;
  }
}
