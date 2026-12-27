package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A175547 Lexicographically earliest sequence of increasing 9-digit zeroless anagrams that share no common digit place with previous terms.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A175547 extends FiniteSequence {

  /** Construct the sequence. */
  public A175547() {
    super(1, FINITE, new Z[0]);
    final Permutation perm = new Permutation(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9});
    final int[] used = new int[9];
    int[] p;
    outer:
    while ((p = perm.next()) != null) {
      for (int k = 0; k < p.length; ++k) {
        if ((used[k] & (1 << p[k])) != 0) {
          continue outer;
        }
      }
      add(Permutation.permToZ(p));
      for (int k = 0; k < p.length; ++k) {
        used[k] |= 1 << p[k];
      }
    }
  }
}
