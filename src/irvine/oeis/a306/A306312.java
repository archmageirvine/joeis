package irvine.oeis.a306;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A306312 Number of terms of the set of divisors of n that are not the product of any other two distinct divisors.
 * @author Gregory Morse
 */
public class A306312 extends LambdaSequence {

  /** Construct the sequence. */
  public A306312() {
    super(1, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      long count = 1;
      for (final Z p : fs.toZArray()) {
        count += Math.min(2, fs.getExponent(p));
      }
      return Z.valueOf(count);
    });
  }
}
