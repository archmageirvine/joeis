package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383094 Number of integer partitions of n having exactly one permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A383094 extends LambdaSequence {

  /** Construct the sequence. */
  public A383094() {
    super(0, n -> {
      Z result = Functions.SIGMA1.z(n).add(Functions.SIGMA0.z(n).multiply2());
      for (final Z d : Jaguar.factor(n).divisors()) {
        result = result.subtract(Functions.SIGMA0.z(d)).subtract(Functions.SIGMA0.z(d.makeOdd()));
      }
      return result;
    }, 1);
  }
}
