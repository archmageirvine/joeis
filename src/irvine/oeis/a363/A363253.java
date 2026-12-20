package irvine.oeis.a363;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363253 a(n) is the smallest n-gonal number which can be represented as the sum of distinct nonzero n-gonal numbers in exactly n ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A363253 extends LambdaSequence {

  /** Construct the sequence. */
  public A363253() {
    super(3, n -> {
      final Map<Z, Long> ways = new HashMap<>();
      ways.put(Z.ZERO, 1L);
      Z polygonal = Z.ZERO;
      for (long k = 0; ; ++k) {
        polygonal = polygonal.add(Z.valueOf(k).multiply(n - 2).add(1));
        // Include the singleton representation.
        if (ways.getOrDefault(polygonal, 0L) == n - 1) {
          return polygonal;
        }
        final Map<Z, Long> before = new HashMap<>(ways);
        for (final Map.Entry<Z, Long> e : before.entrySet()) {
          ways.merge(e.getKey().add(polygonal), e.getValue(), (a, b) -> Math.min(n, a + b));
        }
      }
    });
  }
}
