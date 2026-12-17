package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013372 arctan(sin(x)-sinh(x)) = -2/3!*x^3 - 2/7!*x^7 + 4480/9!*x^9 - 2/11!*x^11 + ...
 * @author Sean A. Irvine
 */
public class A013372 extends EgfSequence {

  /** Construct the sequence. */
  public A013372() {
    super(3, 2, "atan(sin(x)-sinh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) - 3;
  }
}
