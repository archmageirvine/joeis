package irvine.oeis.a003;

import java.util.Arrays;

import irvine.math.group.ReducedFormSieve;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A003420 Values of m in the discriminant D = -4*m leading to a new maximum of the L-function of the Dirichlet series L(1) = Sum_{k=1..oo} Kronecker(D,k)/k.
 * @author Gregory Morse
 */
public class A003420 extends Sequence1 {

  private final boolean mMax;
  private int[] mCounts = new int[1];
  private int[] mAll = new int[1];
  private int mN = 0;
  private Q mRecord = null;

  /**
   * Construct the sequence.
   * @param max select maxima rather than minima
   */
  protected A003420(final boolean max) {
    mMax = max;
  }

  /** Construct the sequence. */
  public A003420() {
    this(true);
  }

  private void extend() {
    final int start = mCounts.length;
    final int[] even = ReducedFormSieve.counts(start, start, false);
    final int[] odd = ReducedFormSieve.counts(start, start, true);
    mCounts = Arrays.copyOf(mCounts, 2 * start);
    mAll = Arrays.copyOf(mAll, 2 * start);
    // Removing forms divisible by 2 leaves those of odd content.
    for (int k = 0; k < start; ++k) {
      final int n = start + k;
      mAll[n] = even[k];
      mCounts[n] = even[k] - ((n & 3) == 0 ? mAll[n / 4] : odd[k]);
    }
    // A form of odd content d reduces to a primitive form at k/d^2.
    for (int d = 3; (long) d * d < mCounts.length; d += 2) {
      final int s = d * d;
      for (int j = (start - 1) / s + 1; j <= (mCounts.length - 1) / s; ++j) {
        mCounts[j * s] -= mCounts[j];
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      if (++mN == mCounts.length) {
        extend();
      }
      // Compare (2L(1)/pi)^2 via the class number formula. The order
      // of discriminant -4 has four units rather than two.
      final Q value = mN == 1 ? new Q(1, 4) : new Q(Z.valueOf(mCounts[mN]).square(), Z.valueOf(mN));
      if (mRecord == null || (mMax ? value.compareTo(mRecord) > 0 : value.compareTo(mRecord) < 0)) {
        mRecord = value;
        return Z.valueOf(mN);
      }
    }
  }
}
