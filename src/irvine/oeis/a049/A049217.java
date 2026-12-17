package irvine.oeis.a049;

import irvine.oeis.gf.EgfSequence;

/**
 * A049217 E.g.f.: (arctanh(x))^6/6! (even powers only).
 * @author Sean A. Irvine
 */
public class A049217 extends EgfSequence {

  /** Construct the sequence. */
  public A049217() {
    super(0, 2, "atanh(x)^6/720");
  }

  @Override
  protected long coefficientIndex(final long n) {
    return super.coefficientIndex(n) + 6;
  }
}
