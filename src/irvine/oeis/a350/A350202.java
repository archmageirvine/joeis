package irvine.oeis.a350;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001865;

/**
 * A350202 Number T(n,k) of nodes in the k-th connected component of all endofunctions on [n] when components are ordered by increasing size; triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A350202 extends Sequence1 {

  private static final class Counts {
    private final Z mCount;
    private final Z[] mSums;

    private Counts(final Z count, final Z... sums) {
      mCount = count;
      mSums = sums;
    }
  }

  private static final Counts EMPTY = new Counts(Z.ONE);
  private static final Counts IMPOSSIBLE = new Counts(Z.ZERO);
  private final List<Counts[]> mRows = new ArrayList<>();
  private final List<Z> mConnected = new ArrayList<>();
  private final A001865 mConnectedFunctions = new A001865();
  private Z[] mCurrent = {};
  private int mPosition = 0;

  /** Construct the sequence. */
  public A350202() {
    mRows.add(new Counts[] {EMPTY});
    mConnected.add(Z.ZERO);
  }

  private Counts get(final int n, final int size) {
    return n == 0 ? EMPTY : size > n ? IMPOSSIBLE : mRows.get(n)[size];
  }

  private void advance() {
    final int n = mRows.size();
    mConnected.add(mConnectedFunctions.next());
    final Counts[] row = new Counts[n + 1];
    mRows.add(row);
    for (int size = n; size > 0; --size) {
      final Counts without = get(n, size + 1);
      Z total = without.mCount;
      final Z[] sums = new Z[n / size];
      Arrays.fill(sums, Z.ZERO);
      System.arraycopy(without.mSums, 0, sums, 0, without.mSums.length);
      Z weight = Z.ONE;
      for (int k = 1, remaining = n - size; remaining >= 0; ++k, remaining -= size) {
        // Choose another component of this size; its siblings are unordered.
        weight = weight.multiply(Binomial.binomial(remaining + size, size)).multiply(mConnected.get(size)).divide(k);
        final Counts tail = get(remaining, size + 1);
        if (!tail.mCount.isZero()) {
          final Z count = weight.multiply(tail.mCount);
          total = total.add(count);
          final Z present = count.multiply(size);
          for (int j = 0; j < k; ++j) {
            sums[j] = sums[j].add(present);
          }
          for (int j = 0; j < tail.mSums.length; ++j) {
            sums[k + j] = sums[k + j].add(tail.mSums[j].multiply(weight));
          }
        }
      }
      row[size] = new Counts(total, sums);
    }
    mCurrent = row[1].mSums;
    mPosition = 0;
  }

  @Override
  public Z next() {
    if (mPosition == mCurrent.length) {
      advance();
    }
    return mCurrent[mPosition++];
  }
}
