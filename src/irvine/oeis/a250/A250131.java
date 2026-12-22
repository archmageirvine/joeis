package irvine.oeis.a250;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A250131 a(n) is the odd part of the digital sum of 3^n divided by the maximal possible power of 3.
 * @author Gregory Morse
 */
public class A250131 extends LambdaSequence {

  /** Construct the sequence. */
  public A250131() {
    super(1, n -> {
      final Z sd = Functions.DIGIT_SUM.z(10, Z.THREE.pow(n));
      final Q value = new Q(sd).divide(new Q(Z.valueOf(3)).pow(Functions.VALUATION.z(sd, Z.valueOf(3)).longValueExact())
        .multiply(new Q(Z.valueOf(2)).pow(Functions.VALUATION.z(sd, Z.valueOf(2)).longValueExact())));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
