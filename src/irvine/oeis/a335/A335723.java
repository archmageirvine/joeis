package irvine.oeis.a335;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A335723 Perfect powers whose totients are factorials.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A335723 extends FiniteSequence {

  /** Construct the sequence. */
  public A335723() {
    super(1, FINITE, new int[0]);
    // Saunders, Theorem 1: the factorial index cannot exceed 61.
    final TreeSet<Z> terms = new TreeSet<>();
    for (int n = 1; n <= 61; ++n) {
      Z remaining = Functions.FACTORIAL.z(n);
      Z candidate = Z.ONE;
      while (!remaining.isOne()) {
        // Every exponent is at least 2, so the largest prime divisor of
        // the remaining totient fixes the next prime and its exponent.
        final Z p = Functions.GPF.z(remaining);
        final Z power = p.pow(Functions.VALUATION.i(remaining, p));
        if (!remaining.mod(p.subtract(1)).isZero()) {
          break;
        }
        remaining = remaining.divide(power).divide(p.subtract(1));
        candidate = candidate.multiply(power).multiply(p);
      }
      if (remaining.isOne() && (candidate.isOne() || candidate.isPower() != null)) {
        terms.add(candidate);
      }
    }
    for (final Z k : terms) {
      add(k);
    }
  }
}
