package irvine.oeis.a038;

import irvine.oeis.FiniteSequence;

/**
 * A038082 Number of n-node rooted identity trees of height at most 3.
 * @author Georg Fischer
 */
public class A038082 extends FiniteSequence {

  // The children form a subset of the trees of smaller height.
  static int[] counts(final int height) {
    if (height == 0) {
      return new int[] {1};
    }
    final int[] children = counts(height - 1);
    int size = 1;
    for (int k = 0; k < children.length; ++k) {
      size += (k + 1) * children[k];
    }
    final int[] trees = new int[size];
    trees[0] = 1;
    for (int k = 0; k < children.length; ++k) {
      for (int i = 0; i < children[k]; ++i) {
        for (int j = size - 1; j > k; --j) {
          trees[j] += trees[j - k - 1];
        }
      }
    }
    return trees;
  }

  /** Construct the sequence. */
  public A038082() {
    super(1, FINITE, counts(3));
  }
}
