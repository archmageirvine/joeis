package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178989 a(n) = (k^k + k!) / (k*(k + 1)), where k = prime(n) - 1.
 * @author Gregory Morse
 */
public class A178989 extends LambdaSequence {

  /** Construct the sequence. */
  public A178989() {
    super(1, n -> {
      final Z k = Functions.PRIME.z(n).subtract(1);
      final Q value = new Q(k).pow(k.longValueExact()).add(Functions.FACTORIAL.z(k)).divide(k.multiply(k.add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
