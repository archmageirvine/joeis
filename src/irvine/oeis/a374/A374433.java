package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374433 Triangle read by rows: T(n, k) = Product_{p in PF(n) intersect PF(k)} p, where PF(a) is the set of the prime factors of a.
 * @author Gregory Morse
 */
public class A374433 extends LambdaTriangle {

  /** Construct the sequence. */
  public A374433() {
    super(0, (n, k) -> k == 0 ? Z.ONE : Functions.RAD.z(Functions.GCD.l(n, k)));
  }
}
