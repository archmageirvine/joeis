package irvine.oeis.a060;

import irvine.oeis.FiniteSequence;

/**
 * A060135 Sequence of adjacent transpositions (a[n] a[n]+1), which, when starting from the identity permutation and applied successively, produce a Hamiltonian circuit through all permutations of S_4, in such a way that S_{n-1} is always traversed before the rest of S_n. Furthermore, each subsequence from the first to the (n!-1)-th term is palindromic.
 * @author Gregory Morse
 */
public class A060135 extends FiniteSequence {

  private static boolean search(final int[] path, final int k, final int[] p, final int seen) {
    if (k == path.length) {
      return true;
    }
    // Visit S2, S3 and S4 in turn, mirroring each factorial-length block of vertices.
    final int size = k == 0 ? 2 : k < 5 ? 3 : 4;
    final int mirror = (size == 2 ? 2 : size == 3 ? 6 : 24) - 2 - k;
    for (int j = 1; j < size; ++j) {
      if (mirror >= k || path[mirror] == j) {
        final int t = p[j];
        p[j] = p[j - 1];
        p[j - 1] = t;
        final int mask = 1 << rank(p);
        path[k] = j;
        if ((seen & mask) == 0 && search(path, k + 1, p, seen | mask)) {
          return true;
        }
        p[j - 1] = p[j];
        p[j] = t;
      }
    }
    return false;
  }

  static int rank(final int[] p) {
    // The inversion digits give the reversed colexicographic rank.
    int rank = 0;
    for (int k = p.length - 1; k > 0; --k) {
      rank *= k + 1;
      for (int j = 0; j < k; ++j) {
        if (p[j] > p[k]) {
          ++rank;
        }
      }
    }
    return rank;
  }

  private static int[] path() {
    final int[] path = new int[23];
    if (!search(path, 0, new int[] {0, 1, 2, 3}, 1)) {
      throw new IllegalStateException();
    }
    return path;
  }

  /** Construct the sequence. */
  public A060135() {
    super(0, FINITE, path());
  }
}
