package irvine.oeis.a384;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A384844 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the n-Dorogovtsev-Goltsev-Mendes graph.
 * n-Dorogovtsev-Goltsev-Mendes graph.
 * @author Gregory Morse
 */
public class A384844 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A384844() {
    super(0, "3,-18,-6,27,-9,9,-12,24,-12,0", "1,-9,-4,27,8,4,-31,20,-16,0,12,-24,12,0,0");
    setOffset(1);
  }
}
