package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003719 Expansion of tan(x)*cosh(x).
 * @author Sean A. Irvine
 */
public class A003719 extends EgfSequence {

  /** Construct the sequence. */
  public A003719() {
    super(0, 2, "tan(x)*cosh(x)");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 1;
  }
}
