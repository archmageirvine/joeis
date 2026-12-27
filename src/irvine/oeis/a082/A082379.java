package irvine.oeis.a082;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A082379 Number of length-n 7/3-power-free words over the alphabet {0,1}.
 * @author Gregory Morse
 */
public class A082379 extends Sequence0 {

  private static final class Node {
    private final Node[] mChild = new Node[2];
    private final Node[] mNext = new Node[2];
    private Node mSuffix;
    private int mIndex;
  }

  private static final Node FORBIDDEN = new Node();
  private final List<Node> mStates = new ArrayList<>();
  private final Node mRoot = new Node();
  private final int mExtra;
  private int mN = -1;
  private int mPeriod = 1;
  private int mLength;
  private boolean mChanged;
  private int[] mZero;
  private int[] mOne;
  private Z[] mCount;
  private Z[] mSum;

  A082379(final boolean strict) {
    mExtra = strict ? 3 : 2;
    build();
  }

  /** Construct the sequence. */
  public A082379() {
    this(false);
  }

  // A state remembers the longest suffix that is a proper prefix of
  // a minimal forbidden word. Rebuild only after adding a new pattern.
  private void build() {
    mStates.clear();
    mStates.add(mRoot);
    for (int i = 0; i < mStates.size(); ++i) {
      final Node s = mStates.get(i);
      s.mIndex = i;
      for (int b = 0; b < 2; ++b) {
        final Node fallback = s == mRoot ? mRoot : s.mSuffix.mNext[b];
        final Node child = s.mChild[b];
        if (child == null) {
          s.mNext[b] = fallback;
        } else {
          s.mNext[b] = child;
          if (child != FORBIDDEN) {
            child.mSuffix = fallback;
            mStates.add(child);
          }
        }
      }
    }
    final int size = mStates.size();
    mZero = new int[size];
    mOne = new int[size];
    mCount = new Z[size];
    mSum = new Z[size];
    for (final Node s : mStates) {
      mZero[s.mIndex] = s.mNext[0] == FORBIDDEN ? -1 : s.mNext[0].mIndex;
      mOne[s.mIndex] = s.mNext[1] == FORBIDDEN ? -1 : s.mNext[1].mIndex;
    }
    mCount[0] = Z.ONE;
    mLength = 0;
    mChanged = false;
  }

  private void forbid(final int[] block, final int flip) {
    Node s = mRoot;
    for (int i = 0; i < mN - 1; ++i) {
      final int b = block[i % mPeriod] ^ flip;
      if (s.mChild[b] == null) {
        s.mChild[b] = new Node();
      }
      s = s.mChild[b];
    }
    s.mChild[block[(mN - 1) % mPeriod] ^ flip] = FORBIDDEN;
    mChanged = true;
  }

  // Every new minimal forbidden word repeats a legal period block.
  // Discard repetitions containing a previously forbidden factor.
  private void search(final int[] block, final int k, final Node s) {
    if (k == mPeriod) {
      Node t = s;
      for (int i = k; i < mN; ++i) {
        t = t.mNext[block[i % mPeriod]];
        if (t == FORBIDDEN) {
          return;
        }
      }
      forbid(block, 0);
      forbid(block, 1);
    } else {
      for (int b = 0; b < 2; ++b) {
        if (s.mNext[b] != FORBIDDEN) {
          block[k] = b;
          search(block, k + 1, s.mNext[b]);
        }
      }
    }
  }

  private void step() {
    for (int i = 0; i < mCount.length; ++i) {
      final Z c = mCount[i];
      if (c != null) {
        final int a = mZero[i];
        final int b = mOne[i];
        if (a >= 0) {
          mSum[a] = mSum[a] == null ? c : mSum[a].add(c);
        }
        if (b >= 0) {
          mSum[b] = mSum[b] == null ? c : mSum[b].add(c);
        }
        mCount[i] = null;
      }
    }
    final Z[] t = mCount;
    mCount = mSum;
    mSum = t;
    ++mLength;
  }

  @Override
  public Z next() {
    if (++mN == (7L * mPeriod + mExtra) / 3) {
      search(new int[mPeriod], 1, mRoot.mNext[0]);
      ++mPeriod;
      if (mChanged) {
        build();
      }
    }
    while (mLength < mN) {
      step();
    }
    Z sum = Z.ZERO;
    for (final Z c : mCount) {
      if (c != null) {
        sum = sum.add(c);
      }
    }
    return sum;
  }
}
