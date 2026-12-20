package irvine.oeis.a382;

import java.util.ArrayList;

import irvine.math.graph.CountIndependentSets;
import irvine.math.graph.Graph;
import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A382346 Number of antichains in the Bruhat order on B_n.
 * @author Georg Fischer
 */
public class A382346 extends Sequence1 {

  private int mN = 0;

  // Bruhat order on signed permutations is the restriction of the
  // ordinary order on permutations of -n, ..., -1, 1, ..., n.
  private boolean le(final int[] a, final int[] b) {
    for (final int threshold : a) {
      int balance = 0;
      for (int k = 0; k < a.length; ++k) {
        if (b[k] >= threshold) {
          ++balance;
        }
        if (a[k] >= threshold && --balance < 0) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    ++mN;
    final ArrayList<int[]> elements = new ArrayList<>();
    final Permutation perm = new Permutation(mN);
    int[] p;
    while ((p = perm.next()) != null) {
      for (int signs = 0; signs < 1 << mN; ++signs) {
        final int[] w = new int[2 * mN];
        for (int k = 0; k < mN; ++k) {
          w[mN + k] = (p[k] + 1) * ((signs & (1 << k)) == 0 ? 1 : -1);
          w[mN - 1 - k] = -w[mN + k];
        }
        elements.add(w);
      }
    }
    final Graph g = GraphFactory.create(elements.size());
    for (int i = 0; i < elements.size(); ++i) {
      for (int j = 0; j < i; ++j) {
        final int[] a = elements.get(i);
        final int[] b = elements.get(j);
        if (le(a, b) || le(b, a)) {
          g.addEdge(i, j);
        }
      }
    }
    return Z.valueOf(CountIndependentSets.count(g));
  }
}
