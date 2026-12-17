package irvine.oeis.games;

import java.util.Arrays;

import irvine.oeis.a008.A008575;

/**
 * Scores and sector positions on a standard dartboard.
 * @author Gregory Morse
 */
public final class Dartboard {

  private Dartboard() { }

  /** Number of targets for each positive score, including both bulls. */
  private static int[] targets() {
    final int[] counts = new int[61];
    for (int k = 1; k <= 20; ++k) {
      ++counts[k];
      ++counts[2 * k];
      ++counts[3 * k];
    }
    ++counts[25];
    ++counts[50];
    return counts;
  }

  /** Unordered multisets of positive scores, starting at the minimum total. */
  public static int[] scores(final int darts) {
    final int[] targets = targets();
    final int[][] ways = new int[darts + 1][60 * darts + 1];
    ways[0][0] = 1;
    for (int s = 1; s <= 60; ++s) {
      if (targets[s] != 0) {
        for (int k = 1; k <= darts; ++k) {
          for (int n = s; n <= k * s; ++n) {
            ways[k][n] += ways[k - 1][n - s];
          }
        }
      }
    }
    return Arrays.copyOfRange(ways[darts], darts, ways[darts].length);
  }

  /** Ordered checkouts of at most three darts, distinguishing equal-scoring targets. */
  public static int[] checkouts() {
    final int[] targets = targets();
    final int[] ways = new int[170];
    for (int d = 2; d <= 50; d += 2) {
      if (d <= 40 || d == 50) {
        ++ways[d - 1];
        for (int i = 1; i <= 60; ++i) {
          ways[d + i - 1] += targets[i];
          for (int j = 1; j <= 60; ++j) {
            ways[d + i + j - 1] += targets[i] * targets[j];
          }
        }
      }
    }
    return ways;
  }

  /** Clockwise angles in sector number order, measured from sector six. */
  public static int[] angles(final boolean cumulative) {
    final A008575 sectors = new A008575();
    final int[] angles = new int[20];
    for (int k = 0; k < angles.length; ++k) {
      angles[sectors.next().intValue() - 1] = 18 * ((k + 16) % 20);
    }
    if (cumulative) {
      for (int k = 1; k < angles.length; ++k) {
        angles[k] += 360 * ((angles[k - 1] - angles[k] + 359) / 360);
      }
    }
    return angles;
  }
}
