package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A166967 Triangle read by rows, (Sierpinski's gasket, A047999) * A166966 (diagonalized as a lower triangular matrix).
 * @author Gregory Morse
 */
public class A166967 extends CompletedRowTriangle {

  private Z mDiagonal = Z.ONE;

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = mDiagonal;
    for (int k = 0; k < n; ++k) {
      row[k] = (n & k) == k ? get(k, k) : Z.ZERO;
      mDiagonal = mDiagonal.add(row[k]);
    }
    return row;
  }
}
