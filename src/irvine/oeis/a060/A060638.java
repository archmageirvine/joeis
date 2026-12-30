package irvine.oeis.a060;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A060638 Triangle T(n,k) (0 &lt;= k &lt;= n) giving number of edges in the "flip graph" whose nodes are tilings of the k-dimensional zonotope constructed from n vectors.
 * @author Gregory Morse
 */
public class A060638 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  // Higher Bruhat order: an inversion set has at most one change of
  // membership in every packet. An increasing flip adds one inversion.
  private static final class Counter {
    private final List<List<int[]>> mPackets = new ArrayList<>();
    private final boolean[] mIn;

    private Counter(final int n, final int k) {
      mIn = new boolean[Binomial.binomial(n, k + 1).intValueExact()];
      for (int i = 0; i < mIn.length; ++i) {
        mPackets.add(new ArrayList<>());
      }
      packets(new int[k + 2], 0, n);
    }

    private void packets(final int[] set, final int pos, final int n) {
      if (pos == set.length) {
        // Rank the faces of this set in colex order, omitting one element at a time.
        final int[] packet = new int[set.length];
        for (int i = 0; i < set.length; ++i) {
          int rank = 0;
          int j = 0;
          for (int k = 0; k < set.length; ++k) {
            if (k != i) {
              rank += Binomial.binomial(set[k], ++j).intValueExact();
            }
          }
          packet[set.length - 1 - i] = rank;
          mPackets.get(rank).add(packet);
        }
      } else {
        for (int i = pos == 0 ? 0 : set[pos - 1] + 1; i <= n - set.length + pos; ++i) {
          set[pos] = i;
          packets(set, pos + 1, n);
        }
      }
    }

    private boolean consistent(final int index, final int limit) {
      for (final int[] packet : mPackets.get(index)) {
        boolean changed = false;
        for (int i = 1; i < packet.length && packet[i] <= limit; ++i) {
          if (mIn[packet[i]] != mIn[packet[i - 1]]) {
            if (changed) {
              return false;
            }
            changed = true;
          }
        }
      }
      return true;
    }

    private Z count(final int index) {
      if (index == mIn.length) {
        int flips = 0;
        for (int i = 0; i < index; ++i) {
          if (!mIn[i]) {
            mIn[i] = true;
            if (consistent(i, index - 1)) {
              ++flips;
            }
            mIn[i] = false;
          }
        }
        return Z.valueOf(flips);
      }
      final Z left = consistent(index, index) ? count(index + 1) : Z.ZERO;
      mIn[index] = true;
      final Z right = consistent(index, index) ? count(index + 1) : Z.ZERO;
      mIn[index] = false;
      return left.add(right);
    }
  }

  static Z flips(final int n, final int k) {
    if (k == n) {
      return Z.ZERO;
    }
    if (k == 0) {
      return Z.valueOf(n).shiftLeft(n - 1);
    }
    if (k == 1) {
      return Functions.FACTORIAL.z(n).multiply(n - 1).divide2();
    }
    return new Counter(n, k).count(0);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return flips(mN, mK);
  }
}
