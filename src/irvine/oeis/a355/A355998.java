package irvine.oeis.a355;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355998 Number of fixed orthoplex n-ominoes with cell centers determining (n-2)-space.
 * @author Gregory Morse
 */
public class A355998 extends LambdaSequence {

  /** Construct the sequence. */
  public A355998() {
    super(4, n -> {
      final Q value = new Q(Z.valueOf(2).pow(Z.valueOf(n).subtract(3))).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n)
        .subtract(5).longValueExact())).multiply(Z.valueOf(n).subtract(2)).multiply(Z.valueOf(n)
        .subtract(3).pow(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
