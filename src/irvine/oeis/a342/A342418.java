package irvine.oeis.a342;

import irvine.factor.util.ArithmeticDerivativeBlock;
import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A342418 Composite numbers k such that Euler totient phi(k) is a multiple of the arithmetic derivative of k.
 * @author Gregory Morse
 */
public class A342418 extends Sequence1 {

  private static final int SIZE = 1 << 15;
  private final ArithmeticDerivativeBlock mBlock = new ArithmeticDerivativeBlock(SIZE);
  private final SegmentedMultiplicativeSieve mSieve;
  private long mN = 4;
  private int mIndex = SIZE;

  protected A342418(final boolean sigma) {
    mSieve = sigma ? SegmentedMultiplicativeSieve.sigma(SIZE) : SegmentedMultiplicativeSieve.phi(SIZE);
  }

  /** Construct the sequence. */
  public A342418() {
    this(false);
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == SIZE) {
        mBlock.sieve(mN);
        mSieve.sieve(mN, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      final long n = mN++;
      final long d = mBlock.longValue(k);
      // A derivative too large for a long cannot divide the positive sieve value.
      if (d > 1 && mSieve.value(k) % d == 0) {
        return Z.valueOf(n);
      }
    }
  }
}
