package irvine.oeis.a197;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A197131 Sum of the reflection (absolute) lengths of all elements in the Coxeter group of type D_n.
 * @author Gregory Morse
 */
public class A197131 extends LambdaSequence {

  /** Construct the sequence. */
  public A197131() {
    super(2, n -> {
      final Q value = new Q(Z.valueOf(2).pow(Z.valueOf(n).subtract(1)).multiply(Functions.FACTORIAL.z(n)))
        .multiply(Rationals.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(),
        k -> new Q(Z.valueOf(2).multiply(k).subtract(1), Z.valueOf(2).multiply(k)))
        .add(new Q(Z.valueOf(n).subtract(1), n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
