package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402885 Number of arrangements of n non-attacking rooks on a right triangular board with every square controlled by at least one rook.
 * @author Gregory Morse
 */
public class A402885 extends LambdaSequence {

  /** Construct the sequence. */
  public A402885() {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (long m = 0; m <= n; ++m) {
        for (long k = 0; k <= m; ++k) {
          sum = sum.add(Functions.FACTORIAL.z(k).multiply(Functions.STIRLING2.z(m, k)).multiply(Functions.STIRLING2.z(k + 1 + n - m, k + 1)));
        }
      }
      return sum;
    });
  }
}
