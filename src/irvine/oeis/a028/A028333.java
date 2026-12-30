package irvine.oeis.a028;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A028333 Number of nonzero terms in expansion of square of Vandermonde determinant of order (n+1)x(n+1) in terms of Schur functions.
 * @author Gregory Morse
 */
public class A028333 extends AbstractSequence {

  private int mN = 1;
  private final boolean mSum;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param sum sum the coefficients rather than counting nonzero ones
   */
  protected A028333(final int offset, final boolean sum) {
    super(offset);
    mSum = sum;
  }

  /** Construct the sequence. */
  public A028333() {
    this(1, false);
  }

  @Override
  public Z next() {
    if (++mN > 21) {
      throw new UnsupportedOperationException();
    }
    // Multiplication by the Vandermonde V turns Schur functions into alternants.
    // Encode the strictly decreasing exponents in V^3 as a set of bits.
    long root = 0;
    for (int i = 0; i < mN; ++i) {
      root |= 1L << (3 * i);
    }
    // For D = sum (x_i d/dx_i)^2, (D-E)V^3 = 12 V^3 sum_{i<j} x_i x_j/(x_i-x_j)^2,
    // where E is the sum of squares at the root. Process by increasing (E-D)/2.
    final ArrayList<Map<Long, Z>> levels = new ArrayList<>();
    levels.add(new HashMap<>());
    levels.get(0).put(root, Z.ONE);
    Z res = Z.ZERO;
    for (int h = 0; h < levels.size(); ++h) {
      for (final Map.Entry<Long, Z> e : levels.set(h, null).entrySet()) {
        if (!e.getValue().isZero()) {
          final Z c = h == 0 ? Z.ONE : e.getValue().multiply(-6).divide(h);
          assert h == 0 || c.multiply(h).equals(e.getValue().multiply(-6));
          res = res.add(mSum ? c : Z.ONE);
          final long mask = e.getKey();
          for (long u = mask; u != 0; u &= u - 1) {
            final int i = Long.numberOfTrailingZeros(u);
            for (long v = u & (u - 1); v != 0; v &= v - 1) {
              final int j = Long.numberOfTrailingZeros(v);
              final long rest = mask ^ (1L << i) ^ (1L << j);
              for (int k = 1; 2 * k < j - i; ++k) {
                final long lo = 1L << (i + k);
                final long hi = 1L << (j - k);
                if ((rest & (lo | hi)) == 0) {
                  // Moving the two exponents inwards crosses this many other exponents.
                  final int swaps = Long.bitCount(rest & ((lo - (1L << i)) | ((1L << j) - hi)));
                  final int t = h + k * (j - i - k);
                  while (levels.size() <= t) {
                    levels.add(new HashMap<>());
                  }
                  levels.get(t).merge(rest | lo | hi, c.multiply((swaps & 1) == 0 ? k : -k), Z::add);
                }
              }
            }
          }
        }
      }
    }
    return res;
  }
}
