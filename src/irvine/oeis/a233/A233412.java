package irvine.oeis.a233;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A233412 c-analog of Euler  phi-function: a(n) is number of nonnegative integers not exceeding n and c-prime to n.
 * @author Gregory Morse
 */
public class A233412 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A233412() {
    super(0, 0, parts -> {
      // A common nonempty block exists iff there is a common part.
      final BitSet forbidden = new BitSet();
      int n = 0;
      for (final int part : parts) {
        forbidden.set(part);
        n += part;
      }
      final Z[] ways = new Z[n + 1];
      ways[0] = Z.ONE;
      Z count = Z.ONE;
      for (int i = 1; i < n; ++i) {
        ways[i] = Z.ZERO;
        for (int j = forbidden.nextClearBit(1); j <= i; j = forbidden.nextClearBit(j + 1)) {
          ways[i] = ways[i].add(ways[i - j]);
        }
        count = count.add(ways[i]);
      }
      // At the same bit length the first block must be longer.
      for (int j = n == 0 ? 1 : parts[0] + 1; j <= n; ++j) {
        if (!forbidden.get(j)) {
          count = count.add(ways[n - j]);
        }
      }
      return count;
    });
  }
}
