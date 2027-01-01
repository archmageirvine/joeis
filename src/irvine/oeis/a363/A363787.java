package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.base.RepresentationNivenRuns;

/**
 * A363787 Primitive binary Niven numbers: binary Niven numbers (A049445) that are not twice another binary Niven number.
 * @author Gregory Morse
 */
public class A363787 extends RepresentationNivenRuns {

  /**
   * Construct runs of primitive binary Niven numbers.
   * @param length run length
   */
  protected A363787(final int length) {
    super(length);
  }

  /** Construct the sequence. */
  public A363787() {
    this(1);
  }

  @Override
  protected int weight(final long n) {
    // When the weight divides n, the quotient must be odd.
    final int w = Long.bitCount(n);
    return Long.lowestOneBit(n) == Integer.lowestOneBit(w) ? w : 0;
  }

  @Override
  protected int weight(final Z n) {
    final int w = n.bitCount();
    return n.divide(w).isOdd() ? w : 0;
  }
}
