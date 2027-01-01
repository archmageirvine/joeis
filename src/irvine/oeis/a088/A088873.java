package irvine.oeis.a088;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088873 Number of different values of A000005(d) where d is a divisor of n.
 * @author Gregory Morse
 */
public class A088873 extends LambdaSequence {

  /** Construct the sequence. */
  public A088873() {
    super(1, n -> {
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(Functions.SIGMA0.z(d));
      }
      return Z.valueOf(values.size());
    });
  }
}
