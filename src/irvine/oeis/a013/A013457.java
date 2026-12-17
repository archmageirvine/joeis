package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013457 sin(tan(x)-arctanh(x))=-8/5!*x^5-448/7!*x^7-32384/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013457 extends EgfSequence {

  /** Construct the sequence. */
  public A013457() {
    super(0, 2, "sin(atanh(x)-tan(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 5;
  }
}
