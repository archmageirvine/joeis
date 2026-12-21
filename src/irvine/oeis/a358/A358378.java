package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358378 Numbers k such that the k-th standard ordered rooted tree is fully canonically ordered (counted by A000081).
 * @author Gregory Morse
 */
public class A358378 extends FilterSequence {

  private static int compare(final int a, final int b) {
    final int[] x = StandardOrderedTree.branches(Z.valueOf(a));
    final int[] y = StandardOrderedTree.branches(Z.valueOf(b));
    if (x.length != y.length) {
      return Integer.compare(x.length, y.length);
    }
    for (int k = 0; k < x.length; ++k) {
      if (x[k] != y[k]) {
        return compare(x[k], y[k]);
      }
    }
    return 0;
  }

  private static boolean ordered(final int[] parts) {
    for (int k = 1; k < parts.length; ++k) {
      if (compare(parts[k - 1], parts[k]) > 0) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A358378() {
    super(1, new A000027(), n -> StandardOrderedTree.every(n, A358378::ordered));
  }
}
