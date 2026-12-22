package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A166107 A sequence related to the Madhava-Gregory-Leibniz formula for Pi.
 * @author Gregory Morse
 */
public class A166107 extends LambdaSequence {

  /** Construct the sequence. */
  public A166107() {
    super(0, n -> {
      final Q value = new Q(Functions.MULTIFACTORIAL.z(2, Z.valueOf(2).multiply(n).add(1).longValueExact()),
        Functions.MULTIFACTORIAL.z(2, new Q(Z.valueOf(n).subtract(1), 3).floor().multiply(2)
        .add(1).longValueExact())).multiply(new Q(Z.NEG_ONE.pow(n).multiply(4))
        .multiply(Rationals.SINGLETON.sum(1, n, k -> new Q(Z.NEG_ONE.pow(Z.valueOf(k).add(1)),
        Z.valueOf(2).multiply(k).subtract(1)))).add(new Q(2, Z.valueOf(2).multiply(n).add(1))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
