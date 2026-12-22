package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A245958 Number T(n,k) of endofunctions f on [n] satisfying f^3(i) = i for all i in [k]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A245958 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return EndofunctionPowerPairs.subsetRow(n, 3);
  }

  /** Construct the sequence. */
  public A245958() {
    super();
  }
}
