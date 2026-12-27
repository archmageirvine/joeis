package irvine.oeis.a321;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321993 Numbers having less than 3 unique partitions into exactly 3 parts with the same product: complement of A119028.
 * @author Georg Fischer, Gregory Morse
 */
public class A321993 extends FiniteSequence {

  /** Construct the sequence. */
  public A321993() {
    super(1, FINITE, new Z[0]);
    // A119028 contains all integers from 103 onwards.
    for (int n = 1; n < 103; ++n) {
      final Map<Integer, Integer> counts = new HashMap<>();
      boolean ok = true;
      for (int x = 1; ok && 3 * x <= n; ++x) {
        for (int y = x; 2 * y <= n - x; ++y) {
          if (counts.merge(x * y * (n - x - y), 1, Integer::sum) == 3) {
            ok = false;
            break;
          }
        }
      }
      if (ok) {
        add(Z.valueOf(n));
      }
    }
  }
}
