package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A174624 Triangle read by rows: T(n,k) = prime(n) mod 2^Omega(k), where Omega() is the number of prime divisors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A174624 extends Triangle {

  /** Construct the sequence. */
  public A174624() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Functions.PRIME.z(n + 1L).mod(Z.ONE.shiftLeft(Functions.BIG_OMEGA.i(k + 1L)));
  }
}
