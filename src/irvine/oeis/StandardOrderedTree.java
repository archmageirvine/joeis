package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.z.Z;

/**
 * An ordered rooted tree is ranked one above the composition of its branch ranks.
 * @author Gregory Morse
 */
public final class StandardOrderedTree {

  private StandardOrderedTree() { }

  /**
   * Return the ranks of the branches, in order.
   * @param n tree rank
   * @return branch ranks
   */
  public static int[] branches(final Z n) {
    return CompositionRankFilter.composition(n.subtract(1));
  }

  /**
   * Test the list of branches at every node.
   * @param n tree rank
   * @param test condition on the branch ranks
   * @return whether the condition holds throughout the tree
   */
  public static boolean every(final Z n, final Predicate<int[]> test) {
    final int[] parts = branches(n);
    if (!test.test(parts)) {
      return false;
    }
    for (final int part : parts) {
      if (!every(Z.valueOf(part), test)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count nodes, giving leaves and internal nodes the specified weights.
   * @param parts branch ranks
   * @param leaf weight of a leaf
   * @param internal weight of an internal node
   * @return weighted count
   */
  public static long count(final int[] parts, final int leaf, final int internal) {
    if (parts.length == 0) {
      return leaf;
    }
    long sum = internal;
    for (final int part : parts) {
      sum += count(branches(Z.valueOf(part)), leaf, internal);
    }
    return sum;
  }
}
