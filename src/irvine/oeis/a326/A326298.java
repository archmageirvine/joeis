package irvine.oeis.a326;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A326298 Indices at which record high values occur in A326344.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A326298 extends FiniteSequence {

  private static long bound(final A326344 sequence) {
    // Encode states by 6*a(n) + n mod 6, starting from a(3) = 3.
    // Primes above 3 occur only at residues 1 and 5. Allowing either
    // transition there gives an upper bound which is actually reached.
    final ArrayDeque<Long> queue = new ArrayDeque<>();
    final Set<Long> seen = new HashSet<>();
    queue.add(6L * 3 + 3);
    long max = 0;
    while (!queue.isEmpty()) {
      final long state = queue.remove();
      if (seen.add(state)) {
        final long v = state / 6;
        max = Math.max(max, v);
        final long r = (state + 1) % 6;
        queue.add(6 * sequence.step(v, false) + r);
        if (r == 1 || r == 5) {
          queue.add(6 * sequence.step(v, true) + r);
        }
      }
    }
    return max;
  }

  protected A326298(final boolean indices) {
    super(1, FINITE, new int[0]);
    final A326344 sequence = new A326344();
    final long bound = bound(sequence);
    long record = 0;
    for (long n = 1; record < bound; ++n) {
      final long v = sequence.next().longValueExact();
      if (v > record) {
        add(Z.valueOf(indices ? n : v));
        record = v;
      }
    }
  }

  /** Construct the sequence. */
  public A326298() {
    this(true);
  }
}
