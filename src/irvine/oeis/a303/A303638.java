package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A303638 Coefficients of a representation of gamma_{n-1}(1) - gamma_{n-1}(n) where gamma_n(x) are the generalized Euler-Stieltjes constants, triangle read by rows, for n &gt;= 1 and 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A303638 extends LambdaTriangle {

  /** Construct the sequence. */
  public A303638() {
    super(1, 1, 0, (n, k) -> {
      final Z f = Functions.FACTORIAL.z(n);
      if (k == 0) {
        return f;
      }
      if (Predicates.PRIME.is(k)) {
        // Collect the terms log(k^v)^(n-1) at their prime base.
        Z sum = Z.ZERO;
        int v = 0;
        for (long power = k; power < n; power *= k) {
          sum = sum.add(f.divide(power).multiply(Z.valueOf(++v).pow(n - 1)));
        }
        return sum;
      }
      return k == 1 || Predicates.PRIME_POWER.is(k) ? Z.ZERO : f.divide(k);
    });
  }
}
