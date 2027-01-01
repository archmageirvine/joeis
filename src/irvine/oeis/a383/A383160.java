package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383160 a(n) is the numerator of the mean of the maximum exponents in the prime factorizations of the unitary divisors of n.
 * @author Gregory Morse
 */
public class A383160 extends LambdaSequence {

  protected A383160(final boolean denominator) {
    super(1, n -> {
      final Z[] divisors = Jaguar.factor(n).makeUnitary().divisors();
      long sum = 0;
      for (final Z d : divisors) {
        sum += Jaguar.factor(d).maxExponent();
      }
      final Q mean = new Q(sum, divisors.length);
      return denominator ? mean.den() : mean.num();
    });
  }

  /** Construct the sequence. */
  public A383160() {
    this(false);
  }
}
