package irvine.oeis.a114;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A114747 a(1) = 1, a(2) = 1, a(n+1) = least Fibonacci number of the form k*(a(n-1)) - a(n), not included earlier.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A114747 extends FiniteSequence {

  private static long least(final HashSet<Long> used, final long a, final long b) {
    long x = 0;
    long y = 1;
    boolean possible = false;
    do {
      final long z = x + y;
      x = y;
      y = z;
      if ((x + b) % a == 0) {
        possible = true;
        if (!used.contains(x)) {
          return x;
        }
      }
      // A repeated initial pair modulo a certifies exhaustion if
      // not even a previously used Fibonacci number was admissible.
    } while (possible || x % a != 0 || y % a != 1 % a);
    return 0;
  }

  /** Construct the sequence. */
  public A114747() {
    super(1, FINITE, Z.ONE, Z.ONE);
    final HashSet<Long> used = new HashSet<>();
    used.add(1L);
    long a = 1;
    long b = 1;
    while (true) {
      final long c = least(used, a, b);
      if (c == 0) {
        return;
      }
      add(Z.valueOf(c));
      used.add(c);
      a = b;
      b = c;
    }
  }
}
