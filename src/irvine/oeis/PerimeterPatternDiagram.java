package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.util.Pair;

/**
 * Counts perimeter-pattern rectangles using exact weighted diagrams for the row profiles.
 * @author Gregory Morse
 */
public final class PerimeterPatternDiagram {

  private static final int NODE_LIMIT = 40000;
  private static final int MEMO_LIMIT = 120000;
  private static final int CACHE_LIMIT = 120000;
  static final Ref ZERO = new Ref(0, Z.ZERO);
  static final Ref ONE = new Ref(0, Z.ONE);
  private final int[] mRules;
  private final PerimeterPatternGrid mFallback;
  private final Map<Integer, State> mStates = new LinkedHashMap<>(16, 0.75f, true);
  private final Map<Integer, Integer> mFallbackFrom = new HashMap<>();
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private int mCached = 0;

  /**
   * Set the allowed clockwise words.
   * @param words eight-bit perimeter words
   */
  public PerimeterPatternDiagram(final String... words) {
    mRules = PerimeterPatternGrid.rules(words);
    mFallback = new PerimeterPatternGrid(words);
  }

  private static final class Limit extends RuntimeException {
  }

  static final class Ref extends Pair<Integer, Z> {
    private Ref(final int node, final Z weight) {
      super(node, weight);
    }

    Ref scale(final Z factor) {
      return right().isZero() || factor.isZero() ? ZERO : factor.isOne() ? this : new Ref(left(), right().multiply(factor));
    }
  }

  static final class Diagram {
    private final List<List<Ref>> mNodes = new ArrayList<>();
    private final Map<List<Ref>, Integer> mIndex = new HashMap<>();
    private final Map<Pair<Ref, Ref>, Ref> mSums = new HashMap<>();

    private final boolean mBounded;

    Diagram(final boolean bounded) {
      mBounded = bounded;
      mNodes.add(List.of());
    }

    Ref edge(final int node, final int digit) {
      return mNodes.get(node).get(digit);
    }

    Ref intern(final Ref[] edges) {
      Z gcd = Z.ZERO;
      for (final Ref edge : edges) {
        gcd = gcd.gcd(edge.right());
      }
      if (gcd.isZero()) {
        return ZERO;
      }
      if (!gcd.isOne()) {
        for (int k = 0; k < edges.length; ++k) {
          final Ref edge = edges[k];
          edges[k] = edge.right().isZero() ? ZERO : new Ref(edge.left(), edge.right().divide(gcd));
        }
      }
      final List<Ref> shape = List.of(edges);
      Integer node = mIndex.get(shape);
      if (node == null) {
        node = mNodes.size();
        if (mBounded && node >= NODE_LIMIT) {
          throw new Limit();
        }
        mNodes.add(shape);
        mIndex.put(shape, node);
      }
      return new Ref(node, gcd);
    }

    Ref add(final Ref x, final Ref y) {
      if (x.right().isZero()) {
        return y;
      }
      if (y.right().isZero()) {
        return x;
      }
      if (x.left().equals(y.left())) {
        return new Ref(x.left(), x.right().add(y.right()));
      }
      final Ref first = x.left() < y.left() ? x : y;
      final Ref second = first == x ? y : x;
      final Z gcd = first.right().gcd(second.right());
      final Z a = gcd.isOne() ? first.right() : first.right().divide(gcd);
      final Z b = gcd.isOne() ? second.right() : second.right().divide(gcd);
      final Pair<Ref, Ref> key = new Pair<>(new Ref(first.left(), a), new Ref(second.left(), b));
      Ref sum = mSums.get(key);
      if (sum == null) {
        final Ref[] edges = new Ref[mNodes.get(first.left()).size()];
        for (int k = 0; k < edges.length; ++k) {
          edges[k] = add(mNodes.get(first.left()).get(k).scale(a), mNodes.get(second.left()).get(k).scale(b));
        }
        sum = intern(edges);
        if (mBounded && mSums.size() >= MEMO_LIMIT) {
          throw new Limit();
        }
        mSums.put(key, sum);
      }
      return sum.scale(gcd);
    }

    void seal() {
      mIndex.clear();
      mSums.clear();
    }

    private Z total(final int node, final Z[] memo) {
      if (node == 0) {
        return Z.ONE;
      }
      if (memo[node] == null) {
        Z sum = Z.ZERO;
        for (final Ref edge : mNodes.get(node)) {
          if (!edge.right().isZero()) {
            sum = sum.add(total(edge.left(), memo).multiply(edge.right()));
          }
        }
        memo[node] = sum;
      }
      return memo[node];
    }

    Z total(final Ref root) {
      return total(root.left(), new Z[mNodes.size()]).multiply(root.right());
    }
  }

  private final class Step {
    private final Diagram mBefore;
    private final Diagram mAfter = new Diagram(true);
    private final Map<Long, Ref> mMemo = new HashMap<>();

    private Step(final Diagram before) {
      mBefore = before;
    }

    private Ref move(final int node, final int state, final int prefix) {
      if (node == 0) {
        return ONE;
      }
      final long key = ((long) node << 8) | (state << 2) | prefix;
      Ref result = mMemo.get(key);
      if (result == null) {
        final Ref[] edges = {ZERO, ZERO, ZERO, ZERO};
        for (int mask = prefix < 2 ? 255 : mRules[state]; mask != 0; mask &= mask - 1) {
          final int column = Integer.numberOfTrailingZeros(mask);
          final Ref source = mBefore.mNodes.get(node).get(column & 3);
          if (!source.right().isZero()) {
            final int dest = column >>> 1;
            final Ref tail = move(source.left(), ((state & 7) << 3) | column, Math.min(2, prefix + 1));
            edges[dest] = mAfter.add(edges[dest], tail.scale(source.right()));
          }
        }
        result = mAfter.intern(edges);
        if (mMemo.size() >= MEMO_LIMIT) {
          throw new Limit();
        }
        mMemo.put(key, result);
      }
      return result;
    }
  }

  private final class State {
    private Diagram mDiagram = new Diagram(true);
    private Ref mRoot = ONE;
    private int mHeight = 2;

    private State(final int width) {
      for (int k = 0; k < width; ++k) {
        mRoot = mDiagram.intern(new Ref[] {mRoot, mRoot, mRoot, mRoot});
      }
      mDiagram.seal();
    }

    private void extend(final int height, final List<Z> counts) {
      while (mHeight < height) {
        final Step step = new Step(mDiagram);
        mRoot = mRoot.right().isZero() ? ZERO : step.move(mRoot.left(), 0, 0).scale(mRoot.right());
        mDiagram = step.mAfter;
        mDiagram.seal();
        if (++mHeight - 3 == counts.size()) {
          counts.add(mDiagram.total(mRoot));
        }
      }
    }
  }

  private void retain(final int width, final State state) {
    final int weight = state.mDiagram.mNodes.size();
    while (mCached + weight > CACHE_LIMIT) {
      final int oldest = mStates.keySet().iterator().next();
      mCached -= mStates.remove(oldest).mDiagram.mNodes.size();
    }
    mStates.put(width, state);
    mCached += weight;
  }

  /**
   * Count rectangles with the specified dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of rectangles
   */
  public Z count(final int rows, final int columns) {
    final int width = Math.min(rows, columns);
    final int height = Math.max(rows, columns);
    if (width < 3 || width >= NODE_LIMIT || height >= mFallbackFrom.getOrDefault(width, Integer.MAX_VALUE)) {
      return mFallback.count(rows, columns);
    }
    final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
    if (counts.size() <= height - 3) {
      State state = mStates.remove(width);
      if (state == null) {
        state = new State(width);
      } else {
        mCached -= state.mDiagram.mNodes.size();
      }
      try {
        state.extend(height, counts);
        retain(width, state);
      } catch (final Limit e) {
        // A wide diagram selects the strip algorithm, not a truncated answer.
        mFallbackFrom.put(width, state.mHeight + 1);
        return mFallback.count(rows, columns);
      }
    }
    return counts.get(height - 3);
  }

  /**
   * Count the rectangle of dimensions n+2 by k+2.
   * @param n row index
   * @param k column index
   * @return the rectangle count
   */
  public Z rectangle(final int n, final int k) {
    return count(Math.addExact(n, 2), Math.addExact(k, 2));
  }
}
