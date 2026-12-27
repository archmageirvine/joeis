package irvine.oeis.a037;

import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A037171 Numbers n such that phi(n) = pi(n), i.e., A000010(n) = A000720(n).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A037171 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset index of the first term
   * @param accept condition on phi(n) - pi(n)
   */
  protected A037171(final int offset, final IntPredicate accept) {
    super(offset, FINITE, new Z[0]);
    // For n >= 1000, Rosser and Schoenfeld (3.2), (3.42) give
    // n / phi(n) < 0.7 log(n) and pi(n) < 1.22 n / log(n).
    for (int n = 1; n < 1000; ++n) {
      if (accept.test(Functions.PHI.i(n) - Functions.PRIME_PI.i(n))) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A037171() {
    this(1, d -> d == 0);
  }
}
