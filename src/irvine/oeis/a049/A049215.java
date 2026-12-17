package irvine.oeis.a049;

import irvine.oeis.gf.EgfSequence;

/**
 * A049215 Scaled coefficients of (arctanh x)^4.
 * @author Sean A. Irvine
 */
public class A049215 extends EgfSequence {

  /** Construct the sequence. */
  public A049215() {
    super(0, 2, "atanh(x)^4/24");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 4;
  }
}
