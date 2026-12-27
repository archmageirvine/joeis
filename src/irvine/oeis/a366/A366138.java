package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000326;
import irvine.oeis.triangle.Triangle;

/**
 * A366138 Triangle read by rows. T(n, k) = A000326(n - k + 1) * T(n, k - 1) + T(n - 1, k) for 0 &lt; k &lt; n. T(n, 0) = 1 and T(n, n) = T(n, n - 1) if n &gt; 0.
 * @author Gregory Morse
 */
public class A366138 extends Triangle {

  private final DirectSequence mPolygonal;

  protected A366138(final DirectSequence polygonal) {
    super(0);
    mPolygonal = polygonal;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : get(n, k - 1).multiply(mPolygonal.a(n - k + 1)).add(get(n - 1, k));
  }

  /** Construct the sequence. */
  public A366138() {
    this(new A000326());
  }
}
