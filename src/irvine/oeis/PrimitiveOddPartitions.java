package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Partitions into odd parts classified by whether their gcd is one.
 * @author Gregory Morse
 */
public class PrimitiveOddPartitions extends Sequence0 {

  private final List<Z> mPrimitive = new ArrayList<>();
  private final Sequence mTotal;
  private final boolean mCoprime;
  private final Z mEmpty;

  /**
   * Construct the sequence.
   * @param total counts of all admissible odd partitions from zero
   * @param coprime count partitions with gcd one rather than greater than one
   * @param empty value at zero
   */
  protected PrimitiveOddPartitions(final Sequence total, final boolean coprime, final Z empty) {
    mTotal = total;
    mCoprime = coprime;
    mEmpty = empty;
  }

  @Override
  public Z next() {
    final int n = mPrimitive.size();
    final Z total = mTotal.next();
    if (n == 0) {
      mPrimitive.add(Z.ZERO);
      return mEmpty;
    }
    // Dividing out the odd gcd preserves odd parts and distinctness.
    Z common = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (d.isOdd() && !d.equals(Z.ONE)) {
        common = common.add(mPrimitive.get(n / d.intValue()));
      }
    }
    final Z primitive = total.subtract(common);
    mPrimitive.add(primitive);
    return mCoprime ? primitive : common;
  }
}
