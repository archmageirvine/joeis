package irvine.oeis.a342;

import irvine.math.z.Z;
import irvine.oeis.base.RepresentationNivenRuns;

/**
 * A342426 Niven numbers in base 3/2: numbers divisible by their sum of digits in fractional base 3/2 (A244040).
 * @author Gregory Morse
 */
public class A342426 extends RepresentationNivenRuns {

  private static final byte[] WEIGHT = new byte[1 << 19];
  static {
    for (int k = 1; k < WEIGHT.length; ++k) {
      WEIGHT[k] = (byte) (WEIGHT[2 * (k / 3)] + k % 3);
    }
  }

  /**
   * Construct the sequence for a specified run length.
   * @param length run length
   */
  protected A342426(final int length) {
    super(length);
  }

  /** Construct the sequence. */
  public A342426() {
    this(1);
  }

  @Override
  protected int weight(final long n) {
    int sum = 0;
    long m = n;
    while (m >= WEIGHT.length) {
      sum += (int) (m % 3);
      m = 2 * (m / 3);
    }
    return sum + WEIGHT[(int) m];
  }

  @Override
  protected int weight(final Z n) {
    int sum = 0;
    Z m = n;
    while (m.bitLength() > 62) {
      final Z[] qr = m.divideAndRemainder(Z.THREE);
      sum += qr[1].intValue();
      m = qr[0].multiply2();
    }
    return sum + weight(m.longValue());
  }
}
