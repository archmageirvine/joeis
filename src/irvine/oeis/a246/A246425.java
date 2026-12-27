package irvine.oeis.a246;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A246425 In the Collatz 3x+1 problem: start at an odd number 2n+1 and find the next odd number 2m+1 in the trajectory; then a(n) = m-n.
 * @author Gregory Morse
 */
public class A246425 extends LambdaSequence {

  /** Construct the sequence. */
  public A246425() {
    super(0, n -> {
      final Q value = new Q(Z.SIX.multiply(n).add(4), Z.TWO.pow(Functions.VALUATION.z(Z.SIX
        .multiply(n).add(4), Z.TWO))).subtract(Z.TWO.multiply(n).add(1)).divide(2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
