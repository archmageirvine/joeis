package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A174793 Triangle read by rows: R(n,k) = n mod 2^Omega(k), where Omega( ) is number of prime divisors counted with multiplicity and 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A174793 extends Triangle {

  /** Construct the sequence. */
  public A174793() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(n + 1L).mod(Z.ONE.shiftLeft(Functions.BIG_OMEGA.i(k + 1L)));
  }
}
