package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180866 Square array read by antidiagonals: T(n,k) is the Wiener index of the firecracker graph F(n,k) (n&gt;=1, k&gt;=2). F(n,k) is the graph obtained by the concatenation of n k-stars by linking one leaf from each. The Wiener index of a connected graph is the sum of distances between all unordered pairs of vertices in the graph.
 * @author Gregory Morse
 */
public class A180866 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180866() {
    super(1, 1, 2, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attached(m, n, Z.valueOf(n - 1L).square(), 2L * n - 3, GraphDistanceSums.path(m), false);
  }
}
