package irvine.oeis.a374;

import java.util.function.BiFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A374434 Triangle read by rows: T(n, k) = Product_{p in PF(n) symmetric difference PF(k)} p, where PF(a) is the set of the prime factors of a.
 * @author Gregory Morse
 */
public class A374434 extends LambdaTriangle {

  private static Z rad(final int n) {
    return n == 0 ? Z.ONE : Functions.RAD.z(n);
  }

  protected A374434(final BiFunction<Z, Z, Z> op) {
    super(0, (n, k) -> op.apply(rad(n), rad(k)));
  }

  /** Construct the sequence. */
  public A374434() {
    this((a, b) -> a.lcm(b).divide(a.gcd(b)));
  }
}
