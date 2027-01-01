package irvine.oeis.a225;

import irvine.factor.util.ArithmeticDerivativeBlock;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A225902 Numbers whose arithmetic derivatives are a permutation of their digits.
 * @author Gregory Morse
 */
public class A225902 extends Sequence1 {

  private static final int SIZE = 1 << 15;
  private final ArithmeticDerivativeBlock mBlock = new ArithmeticDerivativeBlock(SIZE);
  private long mN = 1;
  private int mIndex = SIZE;

  protected boolean accept(final long n, final Z d) {
    return n % 9 == d.mod(9) && Functions.DIGIT_SORT_DESCENDING.z(n).equals(Functions.DIGIT_SORT_DESCENDING.z(d));
  }

  @Override
  public Z next() {
    while (true) {
      if (mIndex == SIZE) {
        mBlock.sieve(mN);
        mIndex = 0;
      }
      final Z d = mBlock.value(mIndex++);
      final long n = mN++;
      if (accept(n, d)) {
        return Z.valueOf(n);
      }
    }
  }
}
