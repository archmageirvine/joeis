package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141535 An eighth of the product of three integers surrounding the (n+1)-st prime, minus half of the product of the 3 numbers surrounding n+1.
 * @author Gregory Morse
 */
public class A141535 extends LambdaSequence {

  /** Construct the sequence. */
  public A141535() {
    super(1, n -> {
      final Q value = new Q(Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(1).multiply(Functions.PRIME.z(Z.valueOf(n)
        .add(1))).multiply(Functions.PRIME.z(Z.valueOf(n).add(1)).add(1)), 8).subtract(new Q(Z.valueOf(n)
        .add(1).multiply(n).multiply(Z.valueOf(n).add(2)), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
