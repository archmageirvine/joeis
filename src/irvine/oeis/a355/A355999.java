package irvine.oeis.a355;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A355999 Number of fixed orthoplex n-ominoes with cell centers determining (n-3)-space.
 * @author Gregory Morse
 */
public class A355999 extends LambdaSequence {

  /** Construct the sequence. */
  public A355999() {
    super(6, n -> {
      final Q value = new Q(Z.valueOf(2).pow(Z.valueOf(n).subtract(6))).multiply(new Q(Z.valueOf(n)).pow(Z.valueOf(n)
        .subtract(7).longValueExact())).multiply(Z.valueOf(n).subtract(3)).multiply(Z.valueOf(n)
        .subtract(4)).multiply(Z.valueOf(n).subtract(5)).multiply(Z.valueOf(n).pow(3).multiply(3)
        .subtract(Z.valueOf(n).pow(2).multiply(17)).add(Z.valueOf(21).multiply(n)).subtract(78))
        .divide(3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
