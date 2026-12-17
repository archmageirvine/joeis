package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.PerimeterPatternDiagram.Diagram;
import irvine.oeis.PerimeterPatternDiagram.Ref;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Three-cell line sums using weighted row profiles.
 * @author Gregory Morse
 */
public class LineSumDiagram extends UpperLeftTriangle {

  private final int mQ;
  private final int mSize;
  private final long[] mNext;
  private final long[] mTranspose;
  private final Map<Integer, State> mStrips = new HashMap<>();

  /**
   * Count rectangles with two extra rows and columns.
   * @param q number of symbols starting at zero
   * @param horizontal mask of allowed horizontal sums
   * @param vertical mask of allowed vertical sums
   * @param diagonal mask of allowed diagonal sums
   * @param anti mask of allowed antidiagonal sums
   */
  public LineSumDiagram(final int q, final int horizontal, final int vertical, final int diagonal, final int anti) {
    super(1);
    hasRAM(true);
    if (q < 1 || q > 4) {
      throw new IllegalArgumentException();
    }
    mQ = q;
    mSize = q * q * q;
    mNext = followers(horizontal, vertical, diagonal, anti);
    mTranspose = horizontal == vertical ? mNext : followers(vertical, horizontal, diagonal, anti);
  }

  private static boolean allowed(final int mask, final int sum) {
    return (mask & (1 << sum)) != 0;
  }

  // Encode each column of height three with the top digit least significant.
  private long[] followers(final int horizontal, final int vertical, final int diagonal, final int anti) {
    final long[] result = new long[mSize * mSize + mSize + 1];
    final boolean[] legal = new boolean[mSize];
    final int q2 = mQ * mQ;
    for (int c = 0; c < mSize; ++c) {
      legal[c] = allowed(vertical, c % mQ + c / mQ % mQ + c / q2);
    }
    for (int c = 0; c < mSize; ++c) {
      if (legal[c]) {
        result[result.length - 1] |= 1L << c;
      }
    }
    for (int a = 0; a < mSize; ++a) {
      result[mSize * mSize + a] = result[result.length - 1];
      for (int b = 0; b < mSize; ++b) {
        if (legal[a] && legal[b]) {
          for (int c = 0; c < mSize; ++c) {
            if (legal[c] && allowed(horizontal, a % mQ + b % mQ + c % mQ)
              && allowed(horizontal, a / mQ % mQ + b / mQ % mQ + c / mQ % mQ)
              && allowed(horizontal, a / q2 + b / q2 + c / q2)
              && allowed(diagonal, a % mQ + b / mQ % mQ + c / q2)
              && allowed(anti, a / q2 + b / mQ % mQ + c % mQ)) {
              result[a * mSize + b] |= 1L << c;
            }
          }
        }
      }
    }
    return result;
  }

  private final class Step {
    private final Diagram mBefore;
    private final Diagram mAfter = new Diagram(false);
    private final Map<Long, Ref> mMemo = new HashMap<>();

    private final long[] mRules;

    private Step(final Diagram before, final long[] rules) {
      mBefore = before;
      mRules = rules;
    }

    private Ref move(final int node, final int state) {
      if (node == 0) {
        return PerimeterPatternDiagram.ONE;
      }
      final long key = (long) node * mRules.length + state;
      Ref result = mMemo.get(key);
      if (result == null) {
        final Ref[] edges = new Ref[mQ * mQ];
        Arrays.fill(edges, PerimeterPatternDiagram.ZERO);
        final int base = state == mRules.length - 1 ? mSize * mSize : state % mSize * mSize;
        for (long mask = mRules[state]; mask != 0; mask &= mask - 1) {
          final int column = Long.numberOfTrailingZeros(mask);
          final Ref source = mBefore.edge(node, column % edges.length);
          if (!source.right().isZero()) {
            final int dest = column / mQ;
            final Ref tail = move(source.left(), base + column);
            edges[dest] = mAfter.add(edges[dest], tail.scale(source.right()));
          }
        }
        result = mAfter.intern(edges);
        mMemo.put(key, result);
      }
      return result;
    }
  }

  private final class State extends MemorySequence {
    private Diagram mDiagram = new Diagram(false);
    private Ref mRoot = PerimeterPatternDiagram.ONE;
    private final long[] mRules;

    private State(final int width, final long[] rules) {
      super(3);
      mRules = rules;
      for (int k = 0; k < width; ++k) {
        final Ref[] edges = new Ref[mQ * mQ];
        Arrays.fill(edges, mRoot);
        mRoot = mDiagram.intern(edges);
      }
      mDiagram.seal();
    }

    @Override
    protected Z computeNext() {
      final Step step = new Step(mDiagram, mRules);
      mRoot = mRoot.right().isZero() ? PerimeterPatternDiagram.ZERO : step.move(mRoot.left(), mRules.length - 1).scale(mRoot.right());
      mDiagram = step.mAfter;
      mDiagram.seal();
      return mDiagram.total(mRoot);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k) + 2;
    final boolean transpose = k > n && mNext != mTranspose;
    return mStrips.computeIfAbsent(transpose ? -width : width, w -> new State(width, transpose ? mTranspose : mNext)).a(Math.max(n, k) + 2);
  }
}
