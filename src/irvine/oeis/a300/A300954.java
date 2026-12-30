package irvine.oeis.a300;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A300954 Number of Dyck paths whose sequence of ascent lengths is exactly n+1, n+2, ..., 2n.
 * @author Gregory Morse
 */
public class A300954 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // The cumulative descents before the last ascent, minus their indices,
    // are weakly increasing with bounds i*n + binomial(i, 2).
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] d = new Z[mN];
    Arrays.fill(d, Z.ZERO);
    d[0] = Z.ONE;
    // Expand the Hessenberg determinant, updating each binomial in place.
    for (int i = 1; i < mN; ++i) {
      final long bound = (long) i * mN + (long) i * (i - 1) / 2;
      Z term = d[i - 1];
      for (int j = i; j < mN; ++j) {
        term = term.multiply(bound + 1 - (j - i)).divide(j - i + 1);
        d[j] = d[j].signedAdd(((j - i) & 1) == 0, term);
      }
    }
    return d[mN - 1];
  }
}
