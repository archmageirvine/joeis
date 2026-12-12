package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a004.A004034;
import irvine.oeis.a029.A029752;
import irvine.oeis.a029.A029753;
import junit.framework.TestCase;

/**
 * Checks on formal and geometric odd lattice theta series.
 * @author Gregory Morse
 */
public class OddUnimodularThetaSeriesTest extends TestCase {

  public void testExtremalDimension32() {
    final Sequence lattice = new A029752();
    assertEquals(Z.ONE, lattice.next());
    for (int i = 1; i < 4; ++i) {
      assertEquals(Z.ZERO, lattice.next());
    }
    assertEquals(Z.valueOf(81344), lattice.next());
    final Sequence shadow = new A029753();
    assertEquals(Z.ZERO, shadow.next());
    assertEquals(Z.valueOf(64), shadow.next());
    assertEquals(Z.valueOf(144896), shadow.next());
  }

  private int[] weights() {
    final int[] freq = new int[25];
    // Generator of the cyclic Golay code of length 23, extended by a parity bit.
    final int generator = (1 << 11) | (1 << 9) | (1 << 7) | (1 << 6) | (1 << 5) | 3;
    for (int i = 0; i < 1 << 12; ++i) {
      int word = 0;
      for (int j = 0; j < 12; ++j) {
        if ((i & (1 << j)) != 0) {
          word ^= generator << j;
        }
      }
      final int w = Integer.bitCount(word);
      ++freq[w + (w & 1)];
    }
    return freq;
  }

  public void testDeepHole() {
    final int n = 12;
    final int n8 = 8 * n;
    final int[] weights = weights();
    final long[] counts = new long[n + 1];
    // Independently retain the exact coordinate sum modulo 8 throughout.
    for (int odd = 0; odd <= 1; ++odd) {
      for (int w = 0; w <= 24; ++w) {
        if (weights[w] != 0) {
          long[][] state = new long[n8 + 1][8];
          state[0][0] = 1;
          for (int j = 0; j < 24; ++j) {
            final int mod = odd + (j < w ? 2 : 0);
            final long[][] next = new long[n8 + 1][8];
            for (int x = -(int) Math.sqrt(n8); x * x <= n8; ++x) {
              if ((x & 3) == mod) {
                for (int s = x * x; s <= n8; ++s) {
                  for (int r = 0; r < 8; ++r) {
                    next[s][(r + x) & 7] += state[s - x * x][r];
                  }
                }
              }
            }
            state = next;
          }
          for (int i = 0; i <= n; ++i) {
            counts[i] += weights[w] * state[8 * i][4 * (1 - odd)];
          }
        }
      }
    }
    final Sequence seq = new A004034();
    for (int i = 2; i <= n; ++i) {
      assertEquals(Z.valueOf(counts[i]), seq.next());
    }
  }
}
