package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A351381 Table read by downward antidiagonals: T(n,k) = n*(k+1)^2.
 * @author Gregory Morse
 */
public class A351381 extends LambdaArray {

  /** Construct the sequence. */
  public A351381() {
    super(1, (n, k) -> Z.valueOf(k + 2L).square().multiply(n + 1L));
  }
}
