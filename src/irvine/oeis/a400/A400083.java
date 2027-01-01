
package irvine.oeis.a400;

import java.util.Arrays;
import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400083 Maximum size of a subset of {1,...,n} containing no 3-term arithmetic progression and no 3-term geometric progression.
 * containing no 3-term arithmetic or geometric progression.
 * @author Sean A. Irvine
 */
public class A400083 extends Sequence1 {

  private int mN = 0;
  private BitSet[][] mConflict;
  private int[] mDegree;
  private int mBest;

  /*
   * Record a forbidden triple a,b,c.
   */
  private void addTriple(final int a, final int b, final int c) {
    mConflict[a][b].set(c);
    mConflict[b][a].set(c);
    mConflict[a][c].set(b);
    mConflict[c][a].set(b);
    mConflict[b][c].set(a);
    mConflict[c][b].set(a);
    ++mDegree[a];
    ++mDegree[b];
    ++mDegree[c];
  }

  /*
   * Construct all forbidden triples.
   */
  private void build(final int n) {
    mConflict = new BitSet[n + 1][n + 1];
    mDegree = new int[n + 1];

    for (int a = 1; a <= n; ++a) {
      for (int b = 1; b <= n; ++b) {
        mConflict[a][b] = new BitSet(n + 1);
      }
    }

    for (int a = 1; a <= n; ++a) {
      for (int b = a + 1; b <= n; ++b) {

        // Arithmetic progression: a, b, 2b-a
        final int c = 2 * b - a;
        if (c <= n) {
          addTriple(a, b, c);
        }

        // Geometric progression: a, b, b^2/a
        final long bb = (long) b * b;
        if (bb % a == 0) {
          final long d = bb / a;
          if (d > b && d <= n) {
            addTriple(a, b, (int) d);
          }
        }
      }
    }
  }

  /*
   * Branch and bound:
   * candidates contains elements still available.
   * selected contains elements already chosen.
   */
  private void search(final BitSet candidates, final BitSet selected) {
    final int size = selected.cardinality();
    if (size + candidates.cardinality() <= mBest) {
      return;
    }

    if (candidates.isEmpty()) {
      mBest = size;
      return;
    }

    // Choose a candidate with highest progression degree.
    int v = -1;
    int maxDegree = -1;
    for (int w = candidates.nextSetBit(0); w >= 0; w = candidates.nextSetBit(w + 1)) {
      if (mDegree[w] > maxDegree) {
        maxDegree = mDegree[w];
        v = w;
      }
    }

    // Branch 1: do not select v.
    final BitSet without = (BitSet) candidates.clone();
    without.clear(v);
    search(without, selected);

    // Branch 2: select v.
    // Remove every element which, together with v and
    // an already selected element, completes a progression.
    final BitSet with = (BitSet) candidates.clone();
    with.clear(v);

    for (int u = selected.nextSetBit(0); u >= 0; u = selected.nextSetBit(u + 1)) {
      with.andNot(mConflict[u][v]);
    }

    final BitSet newSelected = (BitSet) selected.clone();
    newSelected.set(v);
    search(with, newSelected);
  }

  /*
   * Obtain an initial lower bound using a greedy construction.
   */
  private void greedy(final int n) {
    final Integer[] order = new Integer[n];
    for (int k = 0; k < n; ++k) {
      order[k] = k + 1;
    }

    Arrays.sort(order, (a, b) -> Integer.compare(mDegree[b], mDegree[a]));

    final BitSet selected = new BitSet(n + 1);

    for (final int v : order) {
      boolean allowed = true;
      for (int u = selected.nextSetBit(0); u >= 0; u = selected.nextSetBit(u + 1)) {
        if (mConflict[u][v].intersects(selected)) {
          allowed = false;
          break;
        }
      }
      if (allowed) {
        selected.set(v);
      }
    }

    mBest = selected.cardinality();
  }

  @Override
  public Z next() {
    build(++mN);
    greedy(mN);
    final BitSet candidates = new BitSet(mN + 1);
    candidates.set(1, mN + 1);
    search(candidates, new BitSet(mN + 1));
    return Z.valueOf(mBest);
  }
}
