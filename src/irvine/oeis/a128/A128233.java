package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.LambdaSequence;

/**
 * A128233 Average of p(n) and p(p(n)), where p(k) is the k-th prime.
 * @author Gregory Morse
 */
public class A128233 extends LambdaSequence {

  /** Construct the sequence. */
  public A128233() {
    super(2, n -> {
      final Q value = new Q(Functions.PRIME.z(n).add(Functions.PRIME.z(Functions.PRIME.z(n))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
