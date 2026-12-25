package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180867 Square array read by antidiagonals: T(m,n) is the Wiener index of the Dutch windmill graph D(m,n) (m&gt;=3, n&gt;=1).
 * @author Gregory Morse
 */
public class A180867 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180867() {
    super(3, 3, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.bouquet(n, m, GraphDistanceSums.cycle(m), GraphDistanceSums.cycleTransmission(m));
  }
}
