package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A217568 Rows of the 8 magic squares of order 3 and magic sum 15, lexicographically sorted.
 * @author Georg Fischer, Gregory Morse
 */
public class A217568 extends FiniteSequence {

  /** Construct the sequence. */
  public A217568() {
    super(1, FINITE, new Z[0]);
    final Permutation perm = new Permutation(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9});
    int[] p;
    while ((p = perm.next()) != null) {
      // The centre is 5, and opposite entries sum to 10.
      if (p[4] == 5 && p[0] + p[8] == 10 && p[1] + p[7] == 10
        && p[2] + p[6] == 10 && p[0] + p[1] + p[2] == 15 && p[0] + p[3] + p[6] == 15) {
        for (final int n : p) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
