package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003700 Expansion of tan(x /cosh(x)).
 * @author Sean A. Irvine
 */
public class A003700 extends EgfSequence {

  /** Construct the sequence. */
  public A003700() {
    super(0, 2, "tan(x/cosh(x))");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
