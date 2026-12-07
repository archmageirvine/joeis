package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedTriangleView;

/**
 * A132844 Triangle, read by rows, where T(n,k) = {T^[(n+k)/2]}( [(n+k)/2], k) for n&gt;=k&gt;=0, so that antidiagonal {2n} equals row n of T^n for n&gt;=0 and odd antidiagonals equal even antidiagonals.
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
