package irvine.oeis.a049;

import irvine.oeis.gf.EgfSequence;

/**
 * A049216 Scaled coefficients of (arctanh x)^5.
 * @author Sean A. Irvine
 */
public class A049216 extends EgfSequence {

  /** Construct the sequence. */
  public A049216() {
    super(0, 2, "atanh(x)^5/120");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 5;
  }
}
