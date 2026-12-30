package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A358549 Triangle read by rows where row n is reversed partial sums of row n of the Sierpinski triangle (A047999).
 * @author Gregory Morse
 */
public class A358549 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    long sum = 0;
    for (int k = n; k >= 0; --k) {
      if ((n & k) == k) {
        ++sum;
      }
      row[k] = Z.valueOf(sum);
    }
    return row;
  }
}
