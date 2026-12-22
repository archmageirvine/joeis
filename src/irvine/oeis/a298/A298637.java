package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A298637 Triangular array of a Catalan number variety: T(n,k) is the number of words consisting of n parentheses containing k well-balanced pairs.
 * @author Gregory Morse
 */
public class A298637 extends LambdaTable {

  /** Construct the sequence. */
  public A298637() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) -> {
      final Q value = new Q(Z.valueOf(n).add(1).subtract(Z.valueOf(2).multiply(k)).pow(2), Z.valueOf(n).add(1))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(k)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
