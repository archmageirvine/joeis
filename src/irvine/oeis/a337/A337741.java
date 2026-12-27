package irvine.oeis.a337;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A337741 Numbers all of whose divisors are Niven numbers (A005349).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A337741 extends FiniteSequence {

  /** Construct the sequence. */
  public A337741() {
    super(1, FINITE, new int[0]);
    // The only Niven primes are the single-digit primes. Every divisor of a term is a term.
    final TreeSet<Long> candidates = new TreeSet<>();
    candidates.add(1L);
    while (!candidates.isEmpty()) {
      final long n = candidates.pollFirst();
      boolean valid = true;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        if (d.mod(Functions.DIGIT_SUM.l(d)) != 0) {
          valid = false;
          break;
        }
      }
      if (valid) {
        add(Z.valueOf(n));
        for (final int p : new int[] {2, 3, 5, 7}) {
          candidates.add(n * p);
        }
      }
    }
  }
}
