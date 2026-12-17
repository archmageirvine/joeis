package irvine.oeis.a400;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A400033 Number of feedback vertex sets in the n-triangular grid graph; equivalently, number of acyclic induced subgraphs (induced forests) in the n-triangular grid graph.
 * @author Sean A. Irvine
 */
public class A400033 extends Sequence0 {

  private static final class State {
    private final int[] mFrontier;
    private final int mDiag;

    State(final int[] frontier, final int diag) {
      mFrontier = frontier;
      mDiag = diag;
    }

    @Override
    public int hashCode() {
      int h = mDiag;
      for (final int x : mFrontier) {
        h = 31 * h + x;
      }
      return h;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      if (mDiag != other.mDiag || mFrontier.length != other.mFrontier.length) {
        return false;
      }
      for (int k = 0; k < mFrontier.length; ++k) {
        if (mFrontier[k] != other.mFrontier[k]) {
          return false;
        }
      }
      return true;
    }
  }

  private int mN = -1;

  private static int[] replace(final int[] st, final int c, final int value, final boolean append, final int nd) {
    final int[] arr = new int[st.length + 1];
    System.arraycopy(st, 0, arr, 0, c);
    arr[c] = value;
    final int suffixLength = Math.max(0, st.length - c - 1);
    if (suffixLength > 0) {
      System.arraycopy(st, c + 1, arr, c + 1, suffixLength);
    }
    if (append) {
      arr[arr.length - 1] = nd;
    }
    return arr;
  }

  private static int[] canonicalize(final int[] arr) {
    final Map<Integer, Integer> mp = new HashMap<>();
    mp.put(0, 0);
    final int[] res = new int[arr.length];
    for (int k = 0; k < arr.length; ++k) {
      final Integer v = mp.get(arr[k]);
      if (v != null) {
        res[k] = v;
      } else {
        final int label = mp.size();
        mp.put(arr[k], label);
        res[k] = label;
      }
    }
    return res;
  }

  private static void add(final Map<State, Z> map, final int[] arr, final boolean hasDiag, final Z w) {
    final int[] can = canonicalize(arr);
    final int len = hasDiag ? can.length - 1 : can.length;
    final int[] frontier = new int[len];
    System.arraycopy(can, 0, frontier, 0, len);
    final int diag = hasDiag ? can[can.length - 1] : 0;
    map.merge(new State(frontier, diag), w, Z::add);
  }

  private static boolean distinct(final int a, final int b, final int c) {
    return (b == 0 || a != b) && (c == 0 || a != c) && (c == 0 || b != c);
  }

  private Z compute(final int n) {
    Map<State, Z> dp = new HashMap<>();
    dp.put(new State(new int[0], 0), Z.ONE);
    for (int r = 0; r < n; ++r) {
      Map<State, Z> cur = new HashMap<>();
      for (final Map.Entry<State, Z> e : dp.entrySet()) {
        cur.put(new State(e.getKey().mFrontier, 0), e.getValue());
      }
      for (int c = 0; c <= r; ++c) {
        final Map<State, Z> nxt = new HashMap<>();
        for (final Map.Entry<State, Z> e : cur.entrySet()) {
          final int[] st = e.getKey().mFrontier;
          final int diag = e.getKey().mDiag;
          final Z w = e.getValue();
          final int nd = c < r ? st[c] : 0;
          final int left = c > 0 ? st[c - 1] : 0;
          final int diagonal = c > 0 ? diag : 0;

          // Do not take this position.
          final int[] arr0 = replace(st, c, 0, c < r, nd);
          add(nxt, arr0, c < r, w);

          // Take this position.
          if (distinct(left, diagonal, nd)) {
            final int t;
            if (left != 0) {
              t = left;
            } else if (diagonal != 0) {
              t = diagonal;
            } else if (nd != 0) {
              t = nd;
            } else {
              int max = nd;
              for (final int x : st) {
                max = Math.max(max, x);
              }
              t = max + 1;
            }

            final int[] arr1 = replace(st, c, t, c < r, nd);
            for (int k = 0; k < arr1.length; ++k) {
              final int x = arr1[k];
              if (x != 0 && (x == left || x == diagonal || x == nd)) {
                arr1[k] = t;
              }
            }
            add(nxt, arr1, c < r, w);
          }
        }
        cur = nxt;
      }

      dp = new HashMap<>();
      for (final Map.Entry<State, Z> e : cur.entrySet()) {
        dp.merge(new State(e.getKey().mFrontier, 0), e.getValue(), Z::add);
      }
    }

    Z sum = Z.ZERO;
    for (final Z w : dp.values()) {
      sum = sum.add(w);
    }
    return sum;
  }

  @Override
  public Z next() {
    return compute(++mN);
  }
}

