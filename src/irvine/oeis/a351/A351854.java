package irvine.oeis.a351;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a319.A319442;

/**
 * A351854 Numbers k such that k and k+1 are both divisible by the number of their divisors over the Eisenstein integers.
 * @author Gregory Morse
 */
public class A351854 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 15;
  private final SegmentedMultiplicativeSieve mSieve = SegmentedMultiplicativeSieve.eisensteinDivisors(BLOCK_SIZE, 2);
  private final A319442 mDivisors = new A319442();
  private long mStart = 3 - 2L * BLOCK_SIZE;
  private int mPosition = BLOCK_SIZE;
  private Z mPlusA = Z.ONE;
  private Z mPlusB = Z.ONE;
  private Z mPlus = Z.ONE;
  private Z mTripleA = Z.ONE;
  private Z mTripleB = Z.ONE;
  private Z mTriple = Z.TWO;

  private boolean matches(final Z k) {
    final Z next = k.add(1);
    return k.mod(mDivisors.a(k)).isZero() && next.mod(mDivisors.a(next)).isZero();
  }

  private Z nextPell() {
    if (mPlus.compareTo(mTriple) < 0) {
      final Z candidate = mPlus;
      final Z a = mPlusA.multiply(3).add(mPlusB.multiply(4));
      mPlusB = mPlusA.multiply2().add(mPlusB.multiply(3));
      mPlusA = a;
      mPlus = a.square();
      return candidate;
    }
    final Z candidate = mTriple;
    final Z a = mTripleA.multiply(5).add(mTripleB.multiply(4));
    mTripleB = mTripleA.multiply(6).add(mTripleB.multiply(5));
    mTripleA = a;
    mTriple = a.square().multiply(3).subtract(1);
    return candidate;
  }

  @Override
  public Z next() {
    // The odd member must be a square or three times a square. Apart from a
    // square minus one, the admissible starts are constrained by Pell equations.
    while (true) {
      if (mPosition == BLOCK_SIZE) {
        mStart += 2L * BLOCK_SIZE;
        mSieve.sieve(mStart, 2);
        mPosition = 0;
      }
      final long root = mStart + 2L * mPosition;
      final Z square = Z.valueOf(root).square();
      final Z k = square.subtract(1);
      if (mPlus.min(mTriple).compareTo(k) < 0) {
        final Z candidate = nextPell();
        if (matches(candidate)) {
          return candidate;
        }
      } else if (square.mod(mSieve.value(mPosition++)) == 0) {
        final long lower = root - 1;
        final long upper = root + 1;
        final int a = Long.numberOfTrailingZeros(lower);
        final int b = Long.numberOfTrailingZeros(upper);
        final Z divisors = mDivisors.a(lower >>> a).multiply(mDivisors.a(upper >>> b)).multiply(a + b + 1L);
        if (k.mod(divisors).isZero()) {
          return k;
        }
      }
    }
  }
}
