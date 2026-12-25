package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A192027 Square array read by antidiagonals: W(n,m) (n &gt;= 1, m &gt;= 1) is the Wiener index of the graph G(n,m) obtained from the n-circuit graph by adjoining m pendant edges at each node of the circuit.
 * @author Gregory Morse
 */
public class A192027 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A192027() {
    super(1, 1, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.attached(m, n + 1L, Z.valueOf(n).square(), n, GraphDistanceSums.cycle(m), false);
  }
}
