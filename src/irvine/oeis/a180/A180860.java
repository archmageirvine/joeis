package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180860 Square array read by antidiagonals: T(m,n) is the Wiener index of the tadpole graph L(m,n) (m&gt;=3, n&gt;=1). L(m,n) is the graph obtained by joining with an edge a node in the cycle graph C_m to an end-node of the path graph P_n. The Wiener index of a connected graph is the sum of distances between all unordered pairs of vertices in the graph.
 * @author Gregory Morse
 */
public class A180860 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180860() {
    super(3, 3, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attachPath(m, n, GraphDistanceSums.cycle(m), GraphDistanceSums.cycleTransmission(m));
  }
}
