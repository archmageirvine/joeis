package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351439 Number of prime factors p of n such that p^(1+valuation(n,p)) divides sigma(n).
 * @author Gregory Morse
 */
public class A351439 extends LambdaSequence {

  /** Construct the sequence. */
  public A351439() {
    super(1, n -> {
      final Z s = Functions.SIGMA.z(n);
      long count = 0;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (Functions.VALUATION.i(s, p) > Functions.VALUATION.i(Z.valueOf(n), p)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
