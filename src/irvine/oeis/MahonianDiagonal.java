package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Numbers of permutations of n letters with n - d inversions, for fixed positive d.
 * @author Gregory Morse
 */
public class MahonianDiagonal extends AbstractSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private int mN;

  /**
   * Construct the diagonal starting at n = d.
   * @param d difference between the size and inversion count
   */
  protected MahonianDiagonal(final int d) {
    super(d);
    mN = d - 1;
  }

  // For each pentagonal number keep binomial(n - 1 + j, j), where
  // j is the distance from that number. Both n and j increase by one.
  private Z update(final int index, final long j) {
    if (j == 0) {
      mTerms.add(Z.ONE);
      return Z.ONE;
    }
    final long top = mN - 1L + j;
    final Z term = mTerms.get(index).multiply(top).multiply(top - 1).divide(j).divide(mN - 1);
    mTerms.set(index, term);
    return term;
  }

  @Override
  public Z next() {
    final int r = ++mN - getOffset();
    // Below degree n, [n]! agrees with Euler's pentagonal series divided by (1 - x)^n.
    Z sum = update(0, r);
    int index = 0;
    for (long k = 1; k * (3 * k - 1) / 2 <= r; ++k) {
      final long j = r - k * (3 * k - 1) / 2;
      sum = sum.signedAdd((k & 1) == 0, update(++index, j));
      if (j >= k) {
        sum = sum.signedAdd((k & 1) == 0, update(++index, j - k));
      }
    }
    return sum;
  }
}
