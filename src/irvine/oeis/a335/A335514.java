package irvine.oeis.a335;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A335514 Number of (1,2,3)-matching compositions of n.
 * @author Gregory Morse
 */
public class A335514 extends Sequence0 {

  private int mN = -1;
  private Z[] mAvoid = new Z[0];

  private Z tableaux(final int a, final int b) {
    return a < b ? Z.ZERO : Binomial.binomial(a + b, b).multiply(a - b + 1).divide(a + 1);
  }

  private void build(final int limit) {
    // Dual RSK: avoiding 123 gives a shape with at most two rows.
    // In the two-row Jacobi-Trudi determinant, collect coefficients of
    // h(a)h(b), where h(k) = x^k / Product_{i=1..k} (1-x^i).
    mAvoid = new Z[limit + 1];
    Arrays.fill(mAvoid, Z.ZERO);
    final Z[] diagonal = new Z[limit + 1];
    Arrays.fill(diagonal, Z.ZERO);
    diagonal[0] = Z.ONE;
    for (int b = 0; 2 * b <= limit; ++b) {
      if (b > 0) {
        for (int j = 0; j < 2; ++j) {
          for (int n = b; n <= limit - 2 * b; ++n) {
            diagonal[n] = diagonal[n].add(diagonal[n - b]);
          }
        }
      }
      final Z[] prod = diagonal.clone();
      for (int a = b; a <= limit - b; ++a) {
        final Z weight = tableaux(a, b).subtract(tableaux(a - 1, b + 1));
        for (int n = 0; n <= limit - a - b; ++n) {
          if (a > b && n >= a) {
            prod[n] = prod[n].add(prod[n - a]);
          }
          mAvoid[n + a + b] = mAvoid[n + a + b].add(prod[n].multiply(weight));
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mAvoid.length) {
      build(mN + mN / 8);
    }
    return (mN == 0 ? Z.ONE : Z.ONE.shiftLeft(mN - 1)).subtract(mAvoid[mN]);
  }
}
