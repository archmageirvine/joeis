package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A137227 Triangle T(n, k) = n^(n-1) * Fibonacci(k)^(n+1) - (n-1)! * (Fibonacci(k) - 1) * Sum_{j=0..n} (n*Fibonacci(k))^j/j!, with T(n, 0) = n! and T(n, 1) = n^(n-1), read by rows.
 * @author Gregory Morse
 */
public class A137227 extends LambdaTable {

  /** Construct the sequence. */
  public A137227() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Functions.FACTORIAL.z(n)) : (Z.valueOf(k).equals(Z.valueOf(1)) ? new Q(Z.valueOf(n)).pow(Z.valueOf(n).subtract(1).longValueExact()) : new Q(1, n).multiply(new Q(Functions.FIBONACCI.z(k).pow(Z.valueOf(n).add(1)).multiply(Z.valueOf(n).pow(n))).subtract(new Q(Functions.FACTORIAL.z(n).multiply(Functions.FIBONACCI.z(k).subtract(1))).multiply(Rationals.SINGLETON.sum(0, n, j -> new Q(Z.valueOf(n).pow(j).multiply(Functions.FIBONACCI.z(k).pow(j)), Functions.FACTORIAL.z(j)))))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
