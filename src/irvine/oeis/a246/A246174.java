package irvine.oeis.a246;

import irvine.oeis.FilterSequence;
import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A246174 Triangle read by rows: T(n,k) is the number of vertex pairs at distance k of the Lucas cube Lambda(n) (1&lt;=k&lt;=2*floor(n/2), n&gt;=2).
 * @author Gregory Morse
 */
public class A246174 extends FilterSequence {

  /** Construct the sequence. */
  public A246174() {
    // Omit the zero at distance n for odd n, as in the published rows.
    super(2, new GeneratingFunctionTriangle(1, "[0, 2, 1, -1, 1, 0, 0, -3, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0]",
      "[1, -2, 0, -1, -2, -1, 2, 2, 0, 0, 1, 2, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, 0, 0, 0]"), v -> !v.isZero());
  }
}
