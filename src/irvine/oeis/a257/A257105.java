package irvine.oeis.a257;

import irvine.factor.util.ArithmeticDerivativeBlock;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A257105 Composite numbers n such that n'=(n+8)', where n' is the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A257105 extends Sequence1 {

  private static final int SIZE = 1 << 15;
  private final int mGap;
  private final ArithmeticDerivativeBlock mBlock;
  private long mN = 1;
  private int mIndex = SIZE;

  protected A257105(final int gap) {
    mGap = gap;
    mBlock = new ArithmeticDerivativeBlock(SIZE + gap);
  }

  /** Construct the sequence. */
  public A257105() {
    this(8);
  }

  protected boolean accept(final long n, final Z d, final Z e) {
    return d.compareTo(Z.ONE) > 0 && d.equals(e);
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == SIZE) {
        mBlock.sieve(mN);
        mIndex = 0;
      }
      final int k = mIndex++;
      final long n = mN++;
      if (accept(n, mBlock.value(k), mBlock.value(k + mGap))) {
        return Z.valueOf(n);
      }
    }
  }
}
