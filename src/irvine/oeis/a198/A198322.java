package irvine.oeis.a198;

import irvine.math.graph.MatulaTree;
import irvine.oeis.FilterNumberSequence;

/**
 * A198322 The Matula-Goebel numbers of the rooted trees that have palindromic Wiener polynomials.
 * @author Gregory Morse
 */
public class A198322 extends FilterNumberSequence {

  private static boolean isPalindrome(final MatulaTree tree) {
    final int[] counts = new int[tree.size()];
    tree.distances().forEach(k -> ++counts[k]);
    int d = counts.length - 1;
    while (d > 0 && counts[d] == 0) {
      --d;
    }
    for (int k = 1; k < d; ++k, --d) {
      if (counts[k] != counts[d]) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A198322() {
    super(1, 1, n -> isPalindrome(new MatulaTree(n)));
  }
}
