package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A322550 Table read by ascending antidiagonals: T(n, k) is the minimum number of cubes necessary to fill a right square prism with base area n^2 and height k.
 * @author Gregory Morse
 */
public class A322550 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A322550() {
    super(1, 1, 1, 1, (n, k) -> new Q(Z.valueOf(n).square().multiply(k), Functions.GCD.z(Z.valueOf(n), Z.valueOf(k)).pow(3)).toZ());
  }
}
