package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A091717 Triangular array read by rows: Greatest common divisors of values of the partition function P: T(n,k) = gcd(P(n), P(k)), 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A091717 extends Triangle {

  /** Construct the sequence. */
  public A091717() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Functions.PARTITIONS.z(n + 1L).gcd(Functions.PARTITIONS.z(k));
  }
}
