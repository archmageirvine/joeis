package irvine.oeis.a286;

import java.util.Arrays;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A286330 Number of partitions of n into a squarefree number of squarefree parts.
 * @author Gregory Morse
 */
public class A286330 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[][] p = new Z[mN + 1][mN + 1];
    for (final Z[] row : p) {
      Arrays.fill(row, Z.ZERO);
    }
    p[0][0] = Z.ONE;
    Z sum = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      if (Predicates.SQUARE_FREE.is(k)) {
        for (int i = k; i <= mN; ++i) {
          for (int j = 1; j <= i - k + 1; ++j) {
            p[i][j] = p[i][j].add(p[i - k][j - 1]);
          }
        }
      }
    }
    for (int j = 1; j <= mN; ++j) {
      if (Predicates.SQUARE_FREE.is(j)) {
        sum = sum.add(p[mN][j]);
      }
    }
    return sum;
  }
}
