package irvine.oeis.a004;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A004012 Theta series of hexagonal close-packing.
 * @author Sean A. Irvine
 */
public class A004012 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A004012(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A004012() {
    super(0);
  }

  private int mN = -1;

  // Representations by 3x^2 + 8y^2 + 9z^2.
  private Z a0(final int n) {
    long count = 0;
    for (long y = 0; 8 * y * y <= n; ++y) {
      final long r = n - 8 * y * y;
      for (long z = 0; 9 * z * z <= r; ++z) {
        final long t = r - 9 * z * z;
        final long x = Functions.SQRT.l(t / 3);
        if (3 * x * x == t) {
          count += (x == 0 ? 1 : 2) * (y == 0 ? 1 : 2) * (z == 0 ? 1 : 2);
        }
      }
    }
    return Z.valueOf(count);
  }

  private Z a1(final int n) {
    // eta(x^32)^2/eta(x^16) is the triangular-number series at x^16.
    // Use Jacobi's expansion of eta(x^9)^3 and partitions for 1/eta(x^3).
    Z sum = Z.ZERO;
    for (long k = 0; 8 * k * (k + 1) <= n; ++k) {
      final long r = n - 8 * k * (k + 1);
      if (r % 3 == 0) {
        for (long j = 0; 9 * j * (j + 1) / 2 <= r; ++j) {
          final long m = r / 3 - 3 * j * (j + 1) / 2;
          sum = sum.signedAdd((j & 1) == 0, Functions.PARTITIONS.z(m).multiply(2 * j + 1));
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    return a0(mN).multiply((mN & 1) == 0 ? 1 : 3).add(a1(mN - 3).multiply(6));
  }
}
