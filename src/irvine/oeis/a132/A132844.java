package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;

/**
 * A132844 Triangle obtained by compressing the row indices of A132845.
 * @author Gregory Morse
 */
public class A132844 extends CompletedTriangleView {

  /** Construct the sequence. */
  public A132844() {
    super(new A132845());
  }

  @Override
  protected Z[] computeRow(final int n) {
    final Z[] row = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      row[k] = mSource.get(k + (n - k) / 2, k);
    }
    return row;
  }
}
