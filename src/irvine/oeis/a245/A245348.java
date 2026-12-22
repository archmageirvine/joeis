package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.EndofunctionPowerPairs;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A245348 Number T(n,k) of endofunctions f on [n] that are self-inverse on [k]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A245348 extends CompletedRowTriangle {

  @Override
  protected Z[] computeRow(final int n) {
    return EndofunctionPowerPairs.subsetRow(n, 2);
  }

  /** Construct the sequence. */
  public A245348() {
    super();
  }
}
