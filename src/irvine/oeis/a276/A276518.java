package irvine.oeis.a276;

import java.util.Arrays;
import java.util.HashMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A276518 Number of directed Hamiltonian paths on the n-transposition graph.
 * @author Georg Fischer
 */
public class A276518 extends Sequence1 {

  private int mN = 0;

  // Relabel after each step so the current vertex is always the identity.
  private long count(final int mask, final int[][] swaps, final long[] cache) {
    if (mask == 0) {
      return 1;
    }
    final int key = mask >>> 1;
    if (cache[key] < 0) {
      long sum = 0;
      for (final int[] swap : swaps) {
        if ((mask & (1 << swap[0])) != 0) {
          int next = 0;
          for (int t = mask; t != 0; t &= t - 1) {
            next |= 1 << swap[Integer.numberOfTrailingZeros(t)];
          }
          sum = Math.addExact(sum, count(next & ~1, swaps, cache));
        }
      }
      cache[key] = sum;
    }
    return cache[key];
  }

  @Override
  public Z next() {
    final Z size = Functions.FACTORIAL.z(++mN);
    if (size.compareTo(Z.valueOf(Integer.SIZE)) >= 0) {
      throw new UnsupportedOperationException();
    }
    final int vertices = size.intValue();
    final int[][] perms = new int[vertices][];
    final HashMap<Long, Integer> index = new HashMap<>();
    final Permutation gen = new Permutation(mN);
    for (int k = 0; k < vertices; ++k) {
      perms[k] = gen.next().clone();
      index.put(Permutation.pack(perms[k]), k);
    }
    final int[][] swaps = new int[mN * (mN - 1) / 2][vertices];
    int s = 0;
    for (int i = 0; i < mN; ++i) {
      for (int j = 0; j < i; ++j) {
        for (int k = 0; k < vertices; ++k) {
          final int[] p = perms[k].clone();
          p[i] = perms[k][j];
          p[j] = perms[k][i];
          swaps[s][k] = index.get(Permutation.pack(p));
        }
        ++s;
      }
    }
    final long[] cache = new long[1 << (vertices - 1)];
    Arrays.fill(cache, -1);
    // Each vertex occurs equally often as the first vertex.
    return size.multiply(count((1 << vertices) - 2, swaps, cache));
  }
}
