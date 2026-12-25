package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts zeroless decimal integers by comparing digit sum and digit product.
 * @author Gregory Morse
 */
public class DigitNonunitMultisets extends AbstractSequence {

  private static final class Multiplicities {
    private final int mSize;
    private final Z mFactor;

    private Multiplicities(final int size, final Z denominator) {
      mSize = size;
      mFactor = Functions.FACTORIAL.z(size).divide(denominator);
    }

    private Z count(final int n) {
      return Binomial.binomial(n, mSize).multiply(mFactor);
    }
  }

  private final boolean mEqual;
  private int mN;
  private int mBound = 0;
  private final List<List<Multiplicities>> mGroups = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param offset sequence offset and first length
   * @param equal require equality rather than digit sum greater than product
   */
  protected DigitNonunitMultisets(final int offset, final boolean equal) {
    super(offset);
    mN = offset - 1;
    mEqual = equal;
  }

  private void enumerate(final int next, final long product, final long defect, final int size, final Z divisor) {
    mGroups.get((int) defect).add(new Multiplicities(size, divisor));
    for (int digit = next; digit <= 9; ++digit) {
      long p = product;
      long d = defect;
      for (int k = 1; ; ++k) {
        d += (digit - 1) * (p - 1);
        if (d > mBound) {
          break;
        }
        p *= digit;
        enumerate(digit + 1, p, d, size + k, divisor.multiply(Functions.FACTORIAL.z(k)));
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (mN == 0) {
      return Z.ZERO;
    }
    if (mN > mBound) {
      mBound = Math.max(mN, 2 * mBound);
      mGroups.clear();
      for (int k = 0; k <= mBound; ++k) {
        mGroups.add(new ArrayList<>());
      }
      enumerate(2, 1, 1, 0, Z.ONE);
    }
    Z total = Z.ZERO;
    for (int k = mEqual ? mN : 1; k <= (mEqual ? mN : mN - 1); ++k) {
      for (final Multiplicities m : mGroups.get(k)) {
        total = total.add(m.count(mN));
      }
    }
    return total;
  }
}
