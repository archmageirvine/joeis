package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A110925 a(1) = 1; for n&gt;1, a(n) is the smallest positive integer such that the continued fraction [a(1),a(2),a(3),...,a(n)] has numerator divisible by n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A110925 extends FiniteSequence {

  /** Construct the sequence. */
  public A110925() {
    super(1, FINITE, new Z[0]);
    long previous = 0;
    long current = 1;
    for (long n = 1; ; ++n) {
      // The next numerator is periodic modulo n, so checking 1..n suffices.
      long k = 1;
      while (k <= n && (k * current + previous) % n != 0) {
        ++k;
      }
      if (k > n) {
        return;
      }
      add(Z.valueOf(k));
      final long next = k * current + previous;
      previous = current;
      current = next;
    }
  }
}
