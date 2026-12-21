package irvine.oeis.a358;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.StandardOrderedTree;
import irvine.oeis.a000.A000027;

/**
 * A358458 Numbers k such that the k-th standard ordered rooted tree is weakly transitive (counted by A358454).
 * @author Gregory Morse
 */
public class A358458 extends FilterSequence {

  private static boolean transitive(final Z n) {
    final Set<Integer> seen = new HashSet<>();
    final int[] parts = StandardOrderedTree.branches(n);
    for (final int part : parts) {
      seen.add(part);
    }
    for (final int part : parts) {
      for (final int child : StandardOrderedTree.branches(Z.valueOf(part))) {
        if (!seen.contains(child)) {
          return false;
        }
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A358458() {
    super(1, new A000027(), A358458::transitive);
  }
}
