package irvine.oeis.a308;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.partition.IntegerComposition;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A308478 a(n) = sum of the dimensions of the rational spans of all connected chord diagrams with n chords and any number m of link components, modulo all instances of the 4T-relation.
 * @author Georg Fischer
 */
public class A308478 extends LambdaSequence {

  // Bischof, Kogan and Yetter, arXiv:0801.3253, Sections 3 and 4.
  // The two occurrences of a positive character are the ends of a
  // chord. Zero separates the distinguishable, oriented circles.
  private static final class Diagrams {
    private final Map<String, Integer> mIndex = new HashMap<>();
    private final List<String> mReps = new ArrayList<>();
    private final Map<Integer, TreeMap<Integer, Q>> mPivots = new HashMap<>();
    private final char[] mLabels;
    private final int[] mMate;
    private final int[] mNext;

    private Diagrams(final int n) {
      mLabels = new char[n + 1];
      mMate = new int[2 * n];
      mNext = new int[2 * n];
    }

    private String normalize(final String word) {
      Arrays.fill(mLabels, (char) 0);
      final char[] a = word.toCharArray();
      char label = 0;
      for (int j = 0; j < a.length; ++j) {
        if (a[j] != 0) {
          if (mLabels[a[j]] == 0) {
            mLabels[a[j]] = ++label;
          }
          a[j] = mLabels[a[j]];
        }
      }
      return new String(a);
    }

    private void rotations(final String word, final int start) {
      if (start == word.length()) {
        mIndex.put(normalize(word), mReps.size());
      } else {
        final int end = word.indexOf(0, start);
        for (int k = start; k < end; ++k) {
          rotations(word.substring(0, start) + word.substring(k, end) + word.substring(start, k) + word.substring(end), end + 1);
        }
      }
    }

    private int visit(final int i, final boolean[] seen) {
      if (seen[i]) {
        return 0;
      }
      seen[i] = true;
      return 1 + visit(mNext[i], seen) + visit(mMate[i], seen);
    }

    private void pair(final int start) {
      int i = start;
      while (i < mMate.length && mMate[i] >= 0) {
        ++i;
      }
      if (i == mMate.length) {
        if (visit(0, new boolean[i]) == i) {
          final StringBuilder word = new StringBuilder();
          final char[] labels = new char[i];
          char label = 0;
          for (int j = 0; j < i; ++j) {
            labels[j] = mMate[j] < j ? labels[mMate[j]] : ++label;
            word.append(labels[j]);
            if (mNext[j] <= j) {
              word.append((char) 0);
            }
          }
          final String s = word.toString();
          if (!mIndex.containsKey(s)) {
            rotations(s, 0);
            mReps.add(s);
          }
        }
        return;
      }
      for (int j = i + 1; j < mMate.length; ++j) {
        if (mMate[j] < 0) {
          mMate[i] = j;
          mMate[j] = i;
          pair(i + 1);
          mMate[j] = -1;
        }
      }
      mMate[i] = -1;
    }

    private static void add(final TreeMap<Integer, Q> row, final int col, final Q value) {
      final Q sum = row.getOrDefault(col, Q.ZERO).add(value);
      if (sum.isZero()) {
        row.remove(col);
      } else {
        row.put(col, sum);
      }
    }

    // Sparse elimination over the rationals. Some of the four diagrams
    // can coincide, so combine their coefficients before choosing a pivot.
    private void reduce(final TreeMap<Integer, Q> row) {
      while (!row.isEmpty()) {
        final int col = row.lastKey();
        final TreeMap<Integer, Q> pivot = mPivots.putIfAbsent(col, row);
        if (pivot == null) {
          return;
        }
        final Q scale = row.get(col).divide(pivot.get(col)).negate();
        pivot.forEach((j, v) -> add(row, j, v.multiply(scale)));
      }
    }

    // Slide either end of the adjacent pair across the other chord.
    private void relation(final String s, final int i, final int j, final boolean forward) {
      final char moving = s.charAt(j);
      final char anchor = s.charAt(i);
      final StringBuilder t = new StringBuilder(s);
      final TreeMap<Integer, Q> row = new TreeMap<>();
      add(row, mIndex.get(normalize(s)), Q.ONE);
      t.setCharAt(i, moving);
      t.setCharAt(j, anchor);
      add(row, mIndex.get(normalize(t.toString())), Q.NEG_ONE);
      t.deleteCharAt(i);
      final int k = s.indexOf(anchor) == i ? s.lastIndexOf(anchor) : s.indexOf(anchor);
      final int other = k > i ? k - 1 : k;
      t.insert(other, moving);
      add(row, mIndex.get(normalize(t.toString())), forward ? Q.NEG_ONE : Q.ONE);
      t.setCharAt(other, anchor);
      t.setCharAt(other + 1, moving);
      add(row, mIndex.get(normalize(t.toString())), forward ? Q.ONE : Q.NEG_ONE);
      reduce(row);
    }

    private int dimension(final int m) {
      Arrays.fill(mMate, -1);
      final IntegerComposition comp = new IntegerComposition(mMate.length, m);
      int[] parts;
      while ((parts = comp.next()) != null) {
        int start = 0;
        for (final int len : parts) {
          for (int i = 0; i < len; ++i) {
            mNext[start + i] = start + (i + 1) % len;
          }
          start += len;
        }
        pair(0);
      }
      for (final String s : mReps) {
        int start = 0;
        for (int i = 0; i < s.length(); ++i) {
          if (s.charAt(i) == 0) {
            start = i + 1;
          } else {
            final int j = s.charAt(i + 1) == 0 ? start : i + 1;
            if (s.charAt(i) != s.charAt(j)) {
              relation(s, i, j, true);
              relation(s, j, i, false);
            }
          }
        }
      }
      return mReps.size() - mPivots.size();
    }
  }

  /** Construct the sequence. */
  public A308478() {
    super(1, n -> {
      if (n < 1 || n > 5) {
        throw new UnsupportedOperationException("no further terms known");
      }
      Z sum = Z.ZERO;
      for (int m = 1; m <= n + 1; ++m) {
        sum = sum.add(new Diagrams(n.intValue()).dimension(m));
      }
      return sum;
    });
  }
}
