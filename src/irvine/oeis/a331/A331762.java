package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A331762 Triangle read by rows: T(n,k) (1 &lt;= k &lt;= n) = Sum_{i=1..n, j=1..k, gcd(i,j)=2} (n+1-i)*(k+1-j).
 * @author Gregory Morse
 */
public class A331762 extends LambdaTriangle {

  // Sum of n+1-i over the positive multiples i of d up to n.
  private static Z weight(final long n, final long d) {
    final long q = n / d;
    return Z.valueOf(q).multiply(2 * (n + 1) - (q + 1) * d).divide2();
  }

  /**
   * Weighted positive lattice points with the specified gcd, by Moebius inversion.
   * @param n horizontal bound
   * @param k vertical bound
   * @param gcd required positive gcd
   * @return sum of (n+1-i)(k+1-j) over the selected points (i,j)
   */
  public static Z weighted(final int n, final int k, final int gcd) {
    return Integers.SINGLETON.sum(1, k / gcd, d -> Functions.MOBIUS.z(d).multiply(weight(n, gcd * d)).multiply(weight(k, gcd * d)));
  }

  /** Construct the sequence. */
  public A331762() {
    super(1, 1, 1, (n, k) -> weighted(n, k, 2));
  }
}
