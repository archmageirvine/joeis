package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343654 Number of pairwise coprime sets of divisors &gt; 1 of n.
 * @author Gregory Morse
 */
public class A343654 extends LambdaSequence {

  /** Construct the sequence. */
  public A343654() {
    super(1, n -> {
      // Group by product d. Each block of primes of d determines one divisor.
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        sum = sum.add(Functions.BELL.z(Functions.OMEGA.i(d)));
      }
      return sum;
    });
  }
}
