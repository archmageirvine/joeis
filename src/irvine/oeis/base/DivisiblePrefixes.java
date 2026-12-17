package irvine.oeis.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Positive decimal integers with a prescribed divisor for each prefix length.
 * @author Gregory Morse
 */
public class DivisiblePrefixes extends FiniteSequence {

  /** Output for each nonempty level. */
  protected enum Mode { ALL, COUNT, MIN, MAX }

  /**
   * Construct the sequence.
   * @param divisor divisor for a prefix of the given length
   * @param mode output selection
   */
  protected DivisiblePrefixes(final IntFunction<Z> divisor, final Mode mode) {
    super(1, FINITE, new Z[0]);
    List<Z> level = Collections.singletonList(Z.ZERO);
    for (int k = 1; !level.isEmpty(); ++k) {
      final Z mod = divisor.apply(k);
      final List<Z> next = new ArrayList<>();
      for (final Z prefix : level) {
        final Z base = prefix.multiply(10);
        for (int d = k == 1 ? 1 : 0; d < 10; ++d) {
          final Z n = base.add(d);
          if (n.mod(mod).isZero()) {
            next.add(n);
          }
        }
      }
      if (!next.isEmpty()) {
        switch (mode) {
          case MIN:
            add(next.get(0));
            break;
          case MAX:
            add(next.get(next.size() - 1));
            break;
          case COUNT:
            add(Z.valueOf(next.size()));
            break;
          default:
            next.forEach(this::add);
            break;
        }
      }
      level = next;
    }
  }
}
