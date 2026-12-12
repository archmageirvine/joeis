package irvine.oeis.a351;

import irvine.factor.util.GaussianDivisorCountSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a062.A062327;

/**
 * A351852 Numbers k such that k and k+1 are both divisible by the number of their divisors over the Gaussian integers.
 * @author Gregory Morse
 */
public class A351852 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 15;
  private final GaussianDivisorCountSieve mSieve = new GaussianDivisorCountSieve(BLOCK_SIZE, 2);
  private final A062327 mDivisors = new A062327();
  private long mStart = 3 - 2L * BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;

  @Override
  public Z next() {
    // An admissible odd integer must be a square, since its Gaussian divisor count is odd.
    // The successor of an odd square is 2 mod 8, hence its count is a multiple of 3,
    // but that successor itself is not a multiple of 3. Thus only k = r^2 - 1 need be tested.
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        mStart += 2L * BLOCK_SIZE;
        mSieve.sieve(mStart, 2);
        mPosition = 0;
      }
      final long root = mStart + 2L * mPosition;
      final long count = mSieve.count(mPosition++);
      final Z square = Z.valueOf(root).square();
      if (square.mod(count) == 0) {
        final long lower = root - 1;
        final long upper = root + 1;
        final int a = Long.numberOfTrailingZeros(lower);
        final int b = Long.numberOfTrailingZeros(upper);
        final Z divisors = mDivisors.a(lower >>> a).multiply(mDivisors.a(upper >>> b)).multiply(2L * (a + b) + 1);
        final Z k = square.subtract(1);
        if (k.mod(divisors).isZero()) {
          return k;
        }
      }
    }
  }
}
