package irvine.oeis.a020;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A020488 Numbers n such that tau(n) (or sigma_0(n)) = phi(n).
 * @author Georg Fischer
 */
public class A020488 extends FiniteSequence {

  // Only 2 can decrease phi/tau. For a fixed prime the ratio increases with its exponent.
  private static void search(final TreeSet<Z> terms, final long n, final long phi, final long target, final long first) {
    if (phi == target) {
      terms.add(Z.valueOf(n));
    }
    for (long p = first; phi * (p - 1) <= 2 * target; p = Functions.NEXT_PRIME.l(p)) {
      long power = p;
      long totient = phi * (p - 1);
      for (int e = 1; totient <= (e + 1) * target; ++e) {
        search(terms, n * power, totient, target * (e + 1), Functions.NEXT_PRIME.l(p));
        power *= p;
        totient *= p;
      }
    }
  }

  private static TreeSet<Z> values(final int multiplier) {
    final TreeSet<Z> terms = new TreeSet<>();
    search(terms, 1, 1, multiplier, 2);
    return terms;
  }

  /**
   * Construct the sequence.
   * @param multiplier multiplier of the divisor count
   */
  protected A020488(final int multiplier) {
    super(1, FINITE, values(multiplier));
  }

  /** Construct the sequence. */
  public A020488() {
    this(1);
  }
}
