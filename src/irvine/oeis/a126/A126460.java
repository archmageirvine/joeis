package irvine.oeis.a126;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;
import irvine.oeis.triangle.SubpartitionSequence;

/**
 * A126460 Triangle T, read by rows, where column k of matrix power T^( k(k+1)/2 ) equals left-shifted column (k-1) of T for k&gt;=1.
 * @author Gregory Morse
 */
public class A126460 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      final int col = k;
      final Z constant = Binomial.binomial(col + 2L, 3);
      row[k] = SubpartitionSequence.count(n - col,
        j -> Binomial.binomial(col + j + 2L, 3).subtract(constant).subtract(j),
        j -> get(col + j, col));
    }
    return row;
  }
}
