package irvine.oeis.a244;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A244008 Nonnegative integers with no repeated letters in their combined English decimal digit names.
 * @author Georg Fischer, Gregory Morse
 */
public class A244008 extends FiniteSequence {

  private static void search(final TreeSet<Long> values, final long n, final String letters) {
    for (int d = 0; d < 10; ++d) {
      final String s = letters + English.SINGLETON.toText(d);
      if (s.chars().distinct().count() == s.length()) {
        final long m = n * 10 + d;
        values.add(m);
        if (m != 0) {
          search(values, m, s);
        }
      }
    }
  }

  /** Construct the sequence. */
  public A244008() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> values = new TreeSet<>();
    search(values, 0, "");
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }
}
