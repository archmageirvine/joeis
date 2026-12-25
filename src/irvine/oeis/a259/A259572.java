package irvine.oeis.a259;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A259572 Reciprocity array of 0; rectangular, read by antidiagonals.
 * @author Gregory Morse
 */
public class A259572 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A259572() {
    super(1, 1, 1, 1, (m, n) -> new Q(Z.valueOf(m).multiply(n).subtract(m).subtract(n).add(Functions.GCD.z(Z.valueOf(m), Z.valueOf(n))), 2).toZ());
  }
}
