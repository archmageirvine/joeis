package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174945 A symmetrical triangle sequence based on:q=1/12;t(n,m,q)=12*(Binomial[n, m]*(1 - q) + (((n + m + 1)!/(n + 1)!* m!) + ((2*n - m + 1)!/(n + 1)!*(n - m)!))*q).
 * @author Gregory Morse
 */
public class A174945 extends LambdaTriangle {

  private static Z weight(final int n, final int k, final boolean scaled) {
    final Z b = Binomial.binomial(n + k + 1, k);
    return scaled ? b.multiply(Functions.FACTORIAL.z(k).square()) : b;
  }

  protected A174945(final int q, final boolean scaled) {
    super(0, (n, k) -> Binomial.binomial(n, k).subtract(1).multiply(12 - q)
      .add(weight(n, k, scaled).add(weight(n, n - k, scaled)).subtract(weight(n, n, scaled)).subtract(1).multiply(q)).add(1));
  }

  /** Construct the sequence. */
  public A174945() {
    this(1, true);
  }
}
