package irvine.oeis.a203;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A203603 Numbers n=a+b+c+d such that 0&lt;a&lt;b&lt;c&lt;d and concatenation(n,a,b,c,d) is a permutation of the digits 0,...,9.
 * @author Georg Fischer, Gregory Morse
 */
public class A203603 extends FiniteSequence {

  /** Construct the sequence. */
  public A203603() {
    super(1, FINITE, new Z[0]);
    // The only possible summand lengths are (1,1,2,3) and (1,2,2,2).
    final TreeSet<Z> sums = new TreeSet<>();
    final Permutation perm = new Permutation(10);
    int[] p;
    while ((p = perm.next()) != null) {
      if (p[0] != 0 && p[3] != 0 && p[4] != 0) {
        final int n = 100 * p[0] + 10 * p[1] + p[2];
        final int a = p[3];
        if (a < p[4] && p[5] != 0 && p[7] != 0 && n == a + p[4] + 10 * p[5] + p[6] + 100 * p[7] + 10 * p[8] + p[9]) {
          sums.add(Z.valueOf(n));
        }
        final int b = 10 * p[4] + p[5];
        final int c = 10 * p[6] + p[7];
        final int d = 10 * p[8] + p[9];
        if (b < c && c < d && n == a + b + c + d) {
          sums.add(Z.valueOf(n));
        }
      }
    }
    for (final Z n : sums) {
      add(n);
    }
  }
}
