package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358459 Numbers k such that the k-th standard ordered rooted tree is balanced (counted by A007059).
 * @author Gregory Morse
 */
public class A358459 extends FilterSequence {

  private static int depth(final Z n) {
    int depth = 0;
    for (final int part : StandardOrderedTree.branches(n)) {
      final int d = depth(Z.valueOf(part));
      if (d < 0 || (depth != 0 && depth != d + 1)) {
        return -1;
      }
      depth = d + 1;
    }
    return depth;
  }

  /** Construct the sequence. */
  public A358459() {
    super(1, new A000027(), n -> depth(n) >= 0);
  }
}
