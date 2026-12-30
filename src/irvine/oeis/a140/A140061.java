package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A140061 Triangle of quotients.
 * @author Gregory Morse
 */
public class A140061 extends CompletedRowTriangle {

  /** Construct the sequence. */
  public A140061() {
    setOffset(1);
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    row[n] = Z.valueOf(n + 1);
    for (int k = n; k > 0; --k) {
      row[k - 1] = row[k].divide(k).add(1).multiply(k);
    }
    return row;
  }
}
