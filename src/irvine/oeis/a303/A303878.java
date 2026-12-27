package irvine.oeis.a303;

import java.util.ArrayList;
import java.util.List;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A303878 Consider the representation of some integer (&gt;1) as the sum of distinct unit fraction (&lt;1). The sum of these denominators is least.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A303878 extends FiniteSequence {

  /** Construct the sequence. */
  public A303878() {
    super(1, FINITE, new int[0]);
    final List<Integer> best = new ArrayList<>();
    for (int limit = 2; best.isEmpty(); limit *= 2) {
      search(new ArrayList<>(), 2, Q.ZERO, limit, best);
    }
    for (final int n : best) {
      add(Z.valueOf(n));
    }
  }

  private static int search(final List<Integer> parts, final int start, final Q sum, int budget, final List<Integer> best) {
    if (sum.isInteger() && sum.compareTo(Q.ONE) > 0) {
      best.clear();
      best.addAll(parts);
      return -1;
    }
    for (int d = start; d <= budget; ++d) {
      // The smallest available denominators maximize the attainable sum.
      Q bound = sum;
      int left = budget;
      for (int k = d; k <= left; ++k) {
        bound = bound.add(new Q(1, k));
        left -= k;
      }
      if (bound.compareTo(Q.TWO) < 0) {
        break;
      }
      parts.add(d);
      budget = d + search(parts, d + 1, sum.add(new Q(1, d)), budget - d, best);
      parts.remove(parts.size() - 1);
    }
    return budget;
  }
}
