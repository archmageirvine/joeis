package irvine.oeis.a383;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A383097 Number of integer partitions of n having more than one permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383097 extends LambdaSequence {

  // Weak compositions into d boxes, no box holding a strict majority.
  private static Z balanced(final int d, final int n) {
    return Binomial.binomial(n + d - 1, d - 1)
      .subtract(Binomial.binomial(n - n / 2 + d - 2, d - 1).multiply(d));
  }

  private static Z count(final int n) {
    Z total = Z.ZERO;
    // Use the greatest common run sum (gcd of the totals per letter).
    // For r runs each letter divides n/r. The run counts have gcd 1,
    // so use Moebius inversion to count each partition only once.
    for (final Z runs : Jaguar.factor(n).divisors()) {
      final int r = runs.intValueExact();
      final int d = Functions.SIGMA0.i(n / r);
      if (r > 1 && d > 1) {
        for (final Z q : Jaguar.factor(r).divisors()) {
          final int mu = Functions.MOBIUS.i(q);
          if (mu != 0) {
            total = total.add(balanced(d, r / q.intValueExact()).multiply(mu));
          }
        }
        // A majority of exactly one also works, unless all other
        // runs have the same letter, which gives just one ordering.
        if ((r & 1) != 0) {
          total = total.add(Binomial.binomial(r / 2 + d - 2, d - 2).subtract(d - 1).multiply(d));
        }
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A383097() {
    super(0, n -> count(Math.toIntExact(n)), 0);
  }
}
