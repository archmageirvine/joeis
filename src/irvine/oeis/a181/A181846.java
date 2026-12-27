package irvine.oeis.a181;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.Triangle;

/**
 * A181846 Triangle read by rows: T(n,k) = Sum_{c in P(n,n-k+1)} gcd(c) where P(n,m) = A008284(n,m) is the number of partitions of n into m parts.
 * @author Gregory Morse
 */
public class A181846 extends Triangle {

  private final A008284 mPartitions = new A008284();

  /** Construct the sequence. */
  public A181846() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // Expand each gcd as a sum of totients over its divisors.
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n + 1).divisors()) {
      sum = sum.add(Functions.PHI.z(d).multiply(mPartitions.a((n + 1L) / d.longValue(), n - k + 1L)));
    }
    return sum;
  }
}
