package irvine.oeis.a364;

import java.util.Arrays;

import irvine.math.api.Matrix;
import irvine.math.function.Functions;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A364226 Triangle read by rows: T(n, k) is the number of n X n matrices of rank k using all the first n^2 prime numbers.
 * @author Gregory Morse
 */
public class A364226 extends Sequence1 {

  private Z[] mRow = new Z[0];
  private int mK = 0;

  static Z[] row(final int n) {
    final int size = Math.multiplyExact(n, n);
    final Q[] primes = new Q[size];
    for (int k = 0; k < size; ++k) {
      primes[k] = new Q(Functions.PRIME.z(k + 1));
    }
    final MatrixField<Q> field = new MatrixField<>(n, Rationals.SINGLETON);
    final Matrix<Q> matrix = new DefaultMatrix<>(n, n, Q.ZERO);
    final Z[] counts = new Z[n];
    Arrays.fill(counts, Z.ZERO);
    // Sort the first row and column by independent permutations after
    // moving the least entry to the top left. Each orbit has (n!)^2 elements.
    final Z weight = Functions.FACTORIAL.z(n).square();
    matrix.set(0, 0, primes[0]);
    final Permutation perm = new Permutation(size - 1);
    int[] p;
    outer:
    while ((p = perm.next()) != null) {
      for (int j = 2; j < n; ++j) {
        if (p[j - 2] > p[j - 1] || p[(j - 1) * n - 1] > p[j * n - 1]) {
          continue outer;
        }
      }
      for (int k = 1; k < size; ++k) {
        matrix.set(k / n, k % n, primes[p[k - 1] + 1]);
      }
      final int r = (int) field.rank(matrix) - 1;
      counts[r] = counts[r].add(weight);
    }
    return counts;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = row(mRow.length + 1);
      mK = 0;
    }
    return mRow[mK++];
  }
}
