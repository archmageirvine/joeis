package irvine.oeis.a215;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A215056 a(n) = smallest k such that k is both a sum of n nonzero squares and 50-n nonzero squares.
 * @author Georg Fischer, Gregory Morse
 */
public class A215056 extends FiniteSequence {

  /** Construct the sequence. */
  public A215056() {
    super(1, FINITE, new Z[0]);
    // Bit j of ways[k] records whether k is a sum of j positive squares.
    final ArrayList<Long> ways = new ArrayList<>();
    ways.add(1L);
    for (int n = 1; n < 50; ++n) {
      final long mask = (1L << n) | (1L << (50 - n));
      int k = Math.max(n, 50 - n);
      while (true) {
        while (ways.size() <= k) {
          final int s = ways.size();
          long bits = 0;
          for (int j = 1; j * j <= s; ++j) {
            bits |= ways.get(s - j * j) << 1;
          }
          ways.add(bits);
        }
        if ((ways.get(k) & mask) == mask) {
          add(Z.valueOf(k));
          break;
        }
        ++k;
      }
    }
  }
}
