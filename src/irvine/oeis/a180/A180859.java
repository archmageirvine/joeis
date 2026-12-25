package irvine.oeis.a180;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.recur.GraphDistanceSums;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A180859 Square array read by antidiagonals: T(m,n) is the Wiener index of the windmill graph D(m,n) obtained by taking n copies of the complete graph K_m with a vertex in common (i.e., a bouquet of n pieces of K_m graphs; m&gt;=2, n&gt;=1).
 * @author Gregory Morse
 */
public class A180859 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A180859() {
    super(2, 2, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return GraphDistanceSums.bouquet(n, m, Binomial.binomial(m, 2), m - 1L);
  }
}
