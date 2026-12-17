package irvine.oeis.a049;

import irvine.oeis.gf.EgfSequence;

/**
 * A049214 Scaled coefficients of (arctanh x)^3.
 * @author Sean A. Irvine
 */
public class A049214 extends EgfSequence {

  /** Construct the sequence. */
  public A049214() {
    super(0, 2, "atanh(x)^3/6");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 3;
  }
}
