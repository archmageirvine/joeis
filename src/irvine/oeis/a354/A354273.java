package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A354273 Square array read by ascending antidiagonals: A(n,k) = k^Omega(n).
 * @author Gregory Morse
 */
public class A354273 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A354273() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(k)).pow(Functions.BIG_OMEGA.z(n).longValueExact()).toZ());
  }
}
