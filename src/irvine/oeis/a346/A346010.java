package irvine.oeis.a346;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A346010 a(n) is the denominator of the average number of distinct prime factors of the divisors of n.
 * @author Gregory Morse
 */
public class A346010 extends LambdaSequence {

  /** Construct the sequence. */
  public A346010() {
    super(1, n -> {
      final Z[] divisors = Jaguar.factor(n).divisors();
      long sum = 0;
      for (final Z d : divisors) {
        sum += Functions.OMEGA.l(d);
      }
      return Z.valueOf(divisors.length / Functions.GCD.l(sum, divisors.length));
    });
  }
}
