package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.base.RepresentationNivenRuns;

/**
 * A344342 Numbers k such that k and k + 1 are both Gray-code Niven numbers (A344341).
 * @author Gregory Morse
 */
public class A344342 extends RepresentationNivenRuns {

  /**
   * Construct runs of Gray-code Niven numbers.
   * @param length run length
   */
  protected A344342(final int length) {
    super(length);
  }

  /** Construct the sequence. */
  public A344342() {
    this(2);
  }

  @Override
  protected int weight(final long n) {
    return Long.bitCount(n ^ (n >>> 1));
  }

  @Override
  protected int weight(final Z n) {
    return n.xor(n.divide2()).bitCount();
  }
}
