package irvine.oeis.a107;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107929 Smallest list of integers from 1 to n such that sum of any two adjacent terms is a square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A107929 extends FiniteSequence {

  private static boolean search(final int[] path, final int pos, final boolean[] used) {
    if (pos == path.length) {
      return true;
    }
    for (int k = 1; k <= path.length; ++k) {
      if (!used[k] && (pos == 0 || Predicates.SQUARE.is(k + path[pos - 1]))) {
        used[k] = true;
        path[pos] = k;
        if (search(path, pos + 1, used)) {
          return true;
        }
        used[k] = false;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A107929() {
    super(1, FINITE, new Z[0]);
    for (int n = 2; ; ++n) {
      final int[] path = new int[n];
      if (search(path, 0, new boolean[n + 1])) {
        for (final int k : path) {
          add(Z.valueOf(k));
        }
        return;
      }
    }
  }
}
