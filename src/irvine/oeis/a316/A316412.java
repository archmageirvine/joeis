package irvine.oeis.a316;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A316412 Positive numbers m so that deletion of some or none but not all digits from m yields a noncomposite number.
 * @author Georg Fischer, Gregory Morse
 */
public class A316412 extends FiniteSequence {

  private static void search(final TreeSet<Integer> values, final Fast prime, final List<Integer> subs) {
    for (int d = 1; d <= 9; ++d) {
      final List<Integer> next = new ArrayList<>(subs);
      for (final int m : subs) {
        final int v = 10 * m + d;
        if (v > 1 && !prime.isPrime(v)) {
          break;
        }
        next.add(v);
      }
      if (next.size() == 2 * subs.size()) {
        values.add(next.get(next.size() - 1));
        search(values, prime, next);
      }
    }
  }

  /** Construct the sequence. */
  public A316412() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final TreeSet<Integer> values = new TreeSet<>();
    search(values, prime, List.of(0));
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
