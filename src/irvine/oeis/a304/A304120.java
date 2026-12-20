package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A304120 a(n) is the least k such that there is a permutation of the positive integers from 1 through k for which every pair of adjacent terms sums to a perfect power with exponent n.
 * @author Georg Fischer
 */
public class A304120 extends Sequence1 {

  private int mN = 0;
  private final int[] mPowers = new int[Integer.SIZE];
  private int[] mMask;
  private int[] mEnd;
  private int[] mQueue;
  private int mTail;
  private int mHead;
  private int[] mPrev;
  private long[] mSeen;
  private int[] mTodo;
  private long mStamp;
  private int[] mUndo;
  private int mTop;

  private void push(final int v) {
    mPrev[mTail] = mHead;
    mHead = mTail;
    mQueue[mTail++] = v;
  }

  // Each partial path has two free ends. An isolated vertex points to
  // itself, 0 marks a chosen final endpoint and -1 a saturated vertex.
  private void update(final int v, final int mask, final int end) {
    mUndo[mTop++] = v;
    mUndo[mTop++] = mMask[v];
    mUndo[mTop++] = mEnd[v];
    mMask[v] = mask;
    mEnd[v] = end;
    if (end >= 0 && Integer.bitCount(mask) <= (end == v ? 2 : 1)) {
      push(v);
    }
  }

  private void restore(final int top, final int tail, final int head) {
    mHead = head;
    while (mTop > top) {
      final int end = mUndo[--mTop];
      final int mask = mUndo[--mTop];
      final int v = mUndo[--mTop];
      mEnd[v] = end;
      mMask[v] = mask;
    }
    mTail = tail;
  }

  private int neighbor(final int v, final int bit) {
    return mPowers[Integer.numberOfTrailingZeros(bit)] - v;
  }

  private void use(final int v, final int bit, final int opposite) {
    final int old = mEnd[v];
    final int mask = mMask[v] ^ bit;
    if (old == v) {
      update(v, mask, opposite);
    } else {
      update(v, 0, -1);
      if (old != 0) {
        update(old, mMask[old], opposite);
      }
      for (int u = mask; u != 0; u &= u - 1) {
        final int w = neighbor(v, u);
        update(w, mMask[w] ^ Integer.lowestOneBit(u), mEnd[w]);
      }
    }
  }

  private boolean link(final int v, final int bit, final int left) {
    final int w = neighbor(v, bit);
    final int a = mEnd[v];
    final int b = mEnd[w];
    if (a == w || (a == 0 && b == 0 && left > 1)) {
      return false;
    }
    use(v, bit, b);
    use(w, bit, a);
    // The edge between the new ends would close a cycle.
    if (a > 0 && b > 0) {
      for (int u = mMask[a]; u != 0; u &= u - 1) {
        if (neighbor(a, u) == b) {
          final int edge = Integer.lowestOneBit(u);
          update(a, mMask[a] ^ edge, mEnd[a]);
          update(b, mMask[b] ^ edge, mEnd[b]);
          break;
        }
      }
    }
    return true;
  }

  // Traverse both unused edges and the paths already formed. Each
  // further join must reduce the number of paths by exactly one.
  private boolean connected(final int v, final int left) {
    ++mStamp;
    int tail = 0;
    int paths = 0;
    mTodo[tail++] = v;
    mSeen[v] = mStamp;
    for (int i = 0; i < tail; ++i) {
      final int a = mTodo[i];
      final int b = mEnd[a];
      if (b <= a) {
        ++paths;
      }
      if (b > 0 && mSeen[b] != mStamp) {
        mSeen[b] = mStamp;
        mTodo[tail++] = b;
      }
      for (int u = mMask[a]; u != 0; u &= u - 1) {
        final int w = neighbor(a, u);
        if (mSeen[w] != mStamp) {
          mSeen[w] = mStamp;
          mTodo[tail++] = w;
        }
      }
    }
    return paths == left + 1;
  }

  private boolean solve(int left, final int stops) {
    while (mHead >= 0 && left > 0) {
      final int v = mQueue[mHead];
      mHead = mPrev[mHead];
      if (mEnd[v] < 0) {
        continue;
      }
      final int need = mEnd[v] == v ? 2 : 1;
      final int degree = Integer.bitCount(mMask[v]);
      if (degree < need - 1) {
        return false;
      }
      // Either this is an endpoint, or all remaining edges are forced.
      if (stops > 0 && mEnd[v] != 0) {
        final int top = mTop;
        final int tail = mTail;
        final int head = mHead;
        use(v, 0, 0);
        if (solve(left, stops - 1)) {
          return true;
        }
        restore(top, tail, head);
      }
      if (degree < need) {
        return false;
      }
      for (int j = 0; j < need; ++j) {
        if (mMask[v] == 0 || !link(v, Integer.lowestOneBit(mMask[v]), left--)) {
          return false;
        }
      }
    }
    if (left == 0) {
      return true;
    }
    // With no forced choices, branch on an edge of a low-degree vertex.
    int v = 0;
    for (int i = 1; i < mMask.length; ++i) {
      if (mMask[i] != 0 && (v == 0 || Integer.bitCount(mMask[i]) < Integer.bitCount(mMask[v]))) {
        v = i;
      }
    }
    if (v == 0 || !connected(v, left)) {
      return false;
    }
    final int bit = Integer.lowestOneBit(mMask[v]);
    final int top = mTop;
    final int tail = mTail;
    final int head = mHead;
    if (link(v, bit, left) && solve(left - 1, stops)) {
      return true;
    }
    restore(top, tail, head);
    final int w = neighbor(v, bit);
    update(v, mMask[v] ^ bit, mEnd[v]);
    update(w, mMask[w] ^ bit, mEnd[w]);
    return solve(left, stops);
  }

  private boolean possible(final int k, final int powers) {
    mMask = new int[k + 1];
    int leaves = 0;
    for (int i = k; i > 0; --i) {
      for (int j = 0; j < powers; ++j) {
        final int v = mPowers[j] - i;
        if (v > 0 && v <= k && v != i) {
          mMask[i] |= 1 << j;
        }
      }
      if (mMask[i] == 0 || (Integer.bitCount(mMask[i]) == 1 && ++leaves > 2)) {
        return false;
      }
    }
    mSeen = new long[k + 1];
    mTodo = new int[k + 1];
    mEnd = new int[k + 1];
    mQueue = new int[(powers + 6) * k];
    mPrev = new int[mQueue.length];
    mHead = -1;
    mUndo = new int[3 * mQueue.length];
    mTop = 0;
    mTail = 0;
    // Push leaves last so that they are processed first.
    for (int d = 2; d >= 1; --d) {
      for (int i = 1; i <= k; ++i) {
        mEnd[i] = i;
        if (Integer.bitCount(mMask[i]) == d) {
          push(i);
        }
      }
    }
    return solve(k - 1, 2);
  }

  @Override
  public Z next() {
    ++mN;
    int powers = 0;
    Z next = Z.TWO.pow(mN);
    for (int k = 2; ; ++k) {
      while (next.compareTo(2L * k) < 0) {
        if (powers == mPowers.length) {
          throw new UnsupportedOperationException();
        }
        mPowers[powers++] = next.intValueExact();
        next = Z.valueOf(powers + 2).pow(mN);
      }
      if (possible(k, powers)) {
        return Z.valueOf(k);
      }
    }
  }
}
