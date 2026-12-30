package irvine.oeis.a206;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206028 a(n) is the sum of distinct values of sigma(d) where d runs over the divisors of n and sigma = A000203.
 * @author Gregory Morse
 */
public class A206028 extends LambdaSequence {

  /** Construct the sequence. */
  public A206028() {
    super(1, n -> {
      final HashSet<Z> values = new HashSet<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        values.add(Functions.SIGMA1.z(d));
      }
      return values.stream().reduce(Z.ZERO, Z::add);
    });
  }
}
