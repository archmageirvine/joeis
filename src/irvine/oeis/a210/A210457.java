package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A210457 Triangular array read by rows: T(n,k) is the number of elements x in {1,2,...,n} such that |(f^-1)(x)| = k  over all functions f:{1,2,...,n}-&gt;{1,2,...,n}; n&gt;=0, 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A210457 extends LambdaTable {

  /** Construct the sequence. */
  public A210457() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(new Q(Z.valueOf(n).subtract(1))
        .pow(Z.valueOf(n).subtract(k).longValueExact())).multiply(n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
