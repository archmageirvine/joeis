package irvine.oeis.a349;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A349248 Numbers which are elements of a cycle under iterations of the digit-census function A348783.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A349248 extends FiniteSequence {

  /** Construct the sequence. */
  public A349248() {
    super(1, FINITE, new int[0]);
    // A d-digit input has at most 10 + floor(d/10) output digits.
    // Thus cycles stay within 11 digits. Start with all possible tallies
    // and take successive images until only periodic points remain.
    Set<Long> values = new HashSet<>();
    generate(values, 10, 11, 0);
    while (true) {
      final Set<Long> image = new HashSet<>();
      for (final long k : values) {
        image.add(DigitEdits.digitTally(k, true).longValueExact());
      }
      if (image.size() == values.size()) {
        break;
      }
      values = image;
    }
    for (final long k : new TreeSet<>(values)) {
      add(Z.valueOf(k));
    }
  }

  private static void generate(final Set<Long> values, final int digits, final int remaining, final long prefix) {
    if (digits == 0) {
      values.add(prefix);
    } else {
      for (int k = 0; k <= remaining; ++k) {
        generate(values, digits - 1, remaining - k, prefix * (k < 10 ? 10 : 100) + k);
      }
    }
  }
}
