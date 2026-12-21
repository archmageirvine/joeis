package irvine.oeis.a322;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PartitionSupportSequence;

/**
 * A322335 Number of 2-edge-connected integer partitions of n.
 * @author Gregory Morse
 */
public class A322335 extends PartitionSupportSequence {

  private boolean[][] mAdjacent;
  private boolean[] mSeen;
  private int[] mQueue;
  private int[] mParts;
  private int[] mFree;
  private int[] mUses;
  private int[] mFirst;
  private int[][] mFactors;
  private int mLimit;

  /** Construct the sequence. */
  public A322335() {
    super(1);
  }

  private boolean connected(final int size, final int skip) {
    Arrays.fill(mSeen, 0, size, false);
    final int start = skip == 0 ? 1 : 0;
    mQueue[0] = start;
    mSeen[start] = true;
    int tail = 1;
    for (int head = 0; head < tail; ++head) {
      final boolean[] row = mAdjacent[mParts[mQueue[head]]];
      for (int i = 0; i < size; ++i) {
        if (i != skip && !mSeen[i] && row[mParts[i]]) {
          mSeen[i] = true;
          mQueue[tail++] = i;
        }
      }
    }
    return tail == (skip < 0 ? size : size - 1);
  }

  // All powers of a prime have the same neighbors outside their clique.
  private int powers(final int p, final int first, final int len, final int room) {
    int count = len;
    for (long q = first; q <= room; q *= p) {
      mFree[count++] = (int) q;
    }
    return count;
  }

  private void extend(final int size, final int i, final int weight, final int len) {
    if (i == size) {
      addSupport(mFree, len, weight);
      return;
    }
    final int part = mParts[i];
    final boolean cut = size == 1 || !connected(size, i);
    int count = len;
    boolean exclusive = false;
    for (final int p : mFactors[part]) {
      if (mUses[p] == 1) {
        exclusive = true;
      } else if (mFirst[p] == i) {
        count = powers(p, p, count, mLimit - weight);
      }
    }
    // With only one copy, attaching a prime power whose only neighbor
    // is this part makes it a cut vertex. With two copies it is safe.
    if (!cut) {
      if (!exclusive) {
        mFree[count++] = part;
      }
      extend(size, i + 1, weight, count);
    }
    if ((cut || exclusive) && weight + part <= mLimit) {
      for (final int p : mFactors[part]) {
        if (mUses[p] == 1) {
          count = powers(p, p, count, mLimit - weight - part);
        }
      }
      mFree[count++] = part;
      extend(size, i + 1, weight + part, count);
    }
  }

  private void search(final int size, final int weight, final int start) {
    if (size == 1) {
      // A single mixed part occurring once can support just one prime's clique.
      for (final int p : mFactors[mParts[0]]) {
        for (long q = p; q + weight <= mLimit; q *= p) {
          addSupport(mFree, powers(p, (int) q, 0, mLimit - weight - (int) q), weight + (int) q);
        }
      }
    }
    if (size > 0 && connected(size, -1)) {
      extend(size, 0, weight, 0);
    }
    for (int j = start; j <= mLimit - weight; ++j) {
      if (mFactors[j].length >= 2) {
        mParts[size] = j;
        for (final int p : mFactors[j]) {
          if (++mUses[p] == 1) {
            mFirst[p] = size;
          }
        }
        search(size + 1, weight + j, j + 1);
        for (final int p : mFactors[j]) {
          --mUses[p];
        }
      }
    }
  }

  @Override
  protected void enumerate(final int limit) {
    mLimit = limit;
    mParts = new int[limit];
    mSeen = new boolean[limit];
    mQueue = new int[limit];
    mFree = new int[limit];
    mUses = new int[limit + 1];
    mFirst = new int[limit + 1];
    mAdjacent = new boolean[limit + 1][limit + 1];
    mFactors = new int[limit + 1][];
    for (int i = 2; i <= limit; ++i) {
      mFactors[i] = Arrays.stream(Jaguar.factor(i).toZArray()).mapToInt(Z::intValueExact).toArray();
      for (int j = 2; j < i; ++j) {
        mAdjacent[i][j] = mAdjacent[j][i] = Functions.GCD.i(i, j) > 1;
      }
      // If there are no mixed parts, choose the two smallest powers of one prime.
      if (mFactors[i][0] == i) {
        for (long a = i; 2 * a <= limit; a *= i) {
          for (long b = a; a + b <= limit; b *= i) {
            addSupport(mFree, powers(i, (int) b, 0, limit - (int) (a + b)), (int) (a + b));
          }
        }
      }
    }
    search(0, 0, 6);
  }
}
