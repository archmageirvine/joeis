package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.StandardOrderedTree;

/**
 * A358379 Edge-height (or depth) of the n-th standard ordered rooted tree.
 * @author Gregory Morse
 */
public class A358379 extends CompositionPartSequence {

  private static int height(final int[] parts) {
    int max = 0;
    for (final int part : parts) {
      max = Math.max(max, 1 + height(StandardOrderedTree.branches(Z.valueOf(part))));
    }
    return max;
  }

  /** Construct the sequence. */
  public A358379() {
    super(1, 0, p -> Z.valueOf(height(p)));
  }
}
