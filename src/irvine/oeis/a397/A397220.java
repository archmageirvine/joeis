package irvine.oeis.a397;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A397220 Composite numbers with at least three digits such that every proper contiguous substring of length at least 2 is prime.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A397220 extends FiniteSequence {

  /** Construct the sequence. */
  public A397220() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> level = new TreeSet<>();
    for (long n = 10; n < 100; ++n) {
      if (Z.valueOf(n).isProbablePrime()) {
        level.add(n);
      }
    }
    // Both overlapping substrings of the preceding length must qualify.
    long mod = 100;
    while (!level.isEmpty()) {
      final TreeSet<Long> next = new TreeSet<>();
      for (final long k : level) {
        for (long n = 10 * k; n < 10 * k + 10; ++n) {
          if (level.contains(n % mod)) {
            if (Z.valueOf(n).isProbablePrime()) {
              next.add(n);
            } else {
              add(Z.valueOf(n));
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
