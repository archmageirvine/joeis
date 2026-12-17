package irvine.oeis.a317;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A317248 Semiprimes which when truncated arbitrarily on either side in base 10 yield semiprimes.
 * @author Georg Fischer, Gregory Morse
 */
public class A317248 extends FiniteSequence {

  /** Construct the sequence. */
  public A317248() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> level = new TreeSet<>();
    for (long n = 1; n < 10; ++n) {
      if (Functions.BIG_OMEGA.i(n) == 2) {
        level.add(n);
      }
    }
    // Both overlapping substrings of the preceding length must qualify.
    long mod = 10;
    while (!level.isEmpty()) {
      final TreeSet<Long> next = new TreeSet<>();
      for (final long k : level) {
        add(Z.valueOf(k));
        for (long n = 10 * k; n < 10 * k + 10; ++n) {
          if (level.contains(n % mod)) {
            if (Functions.BIG_OMEGA.i(n) == 2) {
              next.add(n);
            }
          }
        }
      }
      level.clear();
      level.addAll(next);
      mod *= 10;
    }
  }
}
