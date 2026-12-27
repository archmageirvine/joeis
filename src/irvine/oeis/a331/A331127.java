package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A331127 Number of n-regular hypergraphs on 5 labeled vertices.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A331127 extends FiniteSequence {

  // Re-encode a vector of degrees in a larger radix.
  static int index(int v, final int from, final int to) {
    int res = 0;
    for (int p = 1; v > 0; p *= to, v /= from) {
      res += p * (v % from);
    }
    return res;
  }

  protected A331127(final int vertices) {
    super(0, FINITE, new int[0]);
    final int m = 1 << (vertices - 2);
    // dp[t][v] counts choices of t distinct subsets of all but the last
    // vertex (empty subset allowed), with degree vector v in radix t+1.
    final int[][] dp = new int[m + 1][];
    for (int t = 0; t <= m; ++t) {
      dp[t] = new int[(int) Math.pow(t + 1, vertices - 1)];
    }
    dp[0][0] = 1;
    for (int s = 0; s < 2 * m; ++s) {
      for (int t = Math.min(s + 1, m); t > 0; --t) {
        final int mask = index(s, 2, t + 1);
        for (int v = 0; v < dp[t - 1].length; ++v) {
          if (dp[t - 1][v] != 0) {
            dp[t][index(v, t, t + 1) + mask] += dp[t - 1][v];
          }
        }
      }
    }
    // Complementing the family gives the missing sizes above m.
    final long[] all = new long[dp[m].length];
    for (int t = 0; t <= m; ++t) {
      for (int v = 0; v < dp[t].length; ++v) {
        final int k = index(v, t + 1, m + 1);
        all[k] += dp[t][v];
        if (t < m) {
          all[all.length - 1 - k] += dp[t][v];
        }
      }
    }
    // The t edges containing the last vertex contribute v. All other
    // edges must contribute t-v coordinatewise. Remove the empty edge.
    final long[] counts = new long[m + 1];
    for (int t = 0; t <= m; ++t) {
      for (int v = 0; v < dp[t].length; ++v) {
        counts[t] += dp[t][v] * all[index(dp[t].length - 1 - v, t + 1, m + 1)];
      }
    }
    for (int t = 0; t <= 2 * m; ++t) {
      add(Z.valueOf(counts[Math.min(t, 2 * m - t)] / 2));
    }
  }

  /** Construct the sequence. */
  public A331127() {
    this(5);
  }
}
