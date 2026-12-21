package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383095 Number of integer partitions of n having exactly one permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383095 extends LambdaSequence {

  /** Construct the sequence. */
  public A383095() {
    super(0, n -> {
      Z result = Functions.SIGMA0.z(n);
      for (final Z q : Jaguar.factor(n).divisors()) {
        if (q.isOdd() && !q.isOne()) {
          final Z tau = Functions.SIGMA0.z(Z.valueOf(n).divide(q));
          result = result.add(tau.multiply(tau.subtract(1)));
        }
      }
      return result;
    }, 1);
  }
}
