package irvine.oeis.a339;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.PermutationLookup;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064413;
import irvine.util.array.DynamicIntArray;

/**
 * A339731 Let G be the undirected graph with nodes {g_k, k &gt; 0} such that for any k &gt; 0, g_k is connected to g_{k+1} and g_{A064413(k)} is connected to g_{A064413(k+1)}; a(n) is the distance between g_1 and g_n.
 * @author Gregory Morse
 */
public class A339731 extends Sequence1 {

  private int mN = 0;
  private final Search mSearch = new Search(1);

  // The graph is the union of the natural order and EKG order paths.
  static final class Search {
    private final PermutationLookup mEkg = new PermutationLookup(new A064413());
    private final DynamicIntArray mDistance = new DynamicIntArray();
    private List<Integer> mLayer = new ArrayList<>();
    private int mDepth = 0;

    Search(final int start) {
      visit(start);
    }

    private void visit(final int x) {
      if (x > 0 && mDistance.get(x) == 0) {
        mDistance.set(x, mDepth + 1);
        mLayer.add(x);
      }
    }

    int advance() {
      final List<Integer> prev = mLayer;
      mLayer = new ArrayList<>();
      ++mDepth;
      for (final int x : prev) {
        final int k = mEkg.position(x);
        visit(x - 1);
        visit(x + 1);
        if (k > 1) {
          visit(mEkg.value(k - 1));
        }
        visit(mEkg.value(k + 1));
      }
      return mLayer.size();
    }

    Z distance(final int target) {
      while (mDistance.get(target) == 0) {
        advance();
      }
      return Z.valueOf(mDistance.get(target) - 1);
    }
  }

  @Override
  public Z next() {
    return mSearch.distance(++mN);
  }
}
