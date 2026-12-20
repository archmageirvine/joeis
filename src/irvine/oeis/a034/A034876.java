package irvine.oeis.a034;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a322.A322583;

/**
 * A034876 Number of ways to write n! as a product of smaller factorials each greater than 1.
 * @author Sean A. Irvine
 */
public class A034876 extends A322583 {

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 2) {
      return Z.ZERO;
    }
    // The largest factorial must contain the largest prime not exceeding n.
    final int p = Functions.PREV_PRIME.i(n + 1);
    Z sum = Z.ZERO;
    Z rest = Z.ONE;
    int largest = 1;
    for (int k = n - 1; k >= p; --k) {
      rest = rest.multiply(k + 1);
      // A factorization of the quotient must include a multiple of largest!.
      largest = Math.max(largest, Functions.GPF.i(k + 1));
      if (largest <= k && largest <= rest.bitLength() + 1 && rest.mod(Functions.FACTORIAL.z(largest)).isZero()) {
        sum = sum.add(count(rest, k));
      }
    }
    return sum;
  }
}
