package irvine.oeis.a093;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A093536 Least area common to n distinct primitive Pythagorean triangles.
 * @author Georg Fischer
 */
public class A093536 extends LambdaSequence {

  /** Construct the sequence. */
  public A093536() {
    super(1, n -> {
      final Map<Z, Long> counts = new HashMap<>();
      Z best = null;
      for (long m = 2; ; ++m) {
        final Z square = Z.valueOf(m).square();
        // The least possible area for this m is at k = 1.
        if (best != null && square.subtract(1).multiply(m).compareTo(best) >= 0) {
          return best;
        }
        for (long k = m - 1; k > 0; k -= 2) {
          if (Functions.GCD.l(m, k) == 1) {
            final Z area = square.subtract(Z.valueOf(k).square()).multiply(m).multiply(k);
            if (counts.merge(area, 1L, Long::sum).equals(n) && (best == null || area.compareTo(best) < 0)) {
              best = area;
            }
          }
        }
      }
    });
  }
}
