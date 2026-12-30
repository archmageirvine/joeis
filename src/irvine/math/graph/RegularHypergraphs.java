package irvine.math.graph;

import java.nio.IntBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Regular simple hypergraphs on labeled vertices with prescribed edge sizes.
 * @author Gregory Morse
 */
public final class RegularHypergraphs {

  private final int mMin;
  private final int mMax;
  private final Map<IntBuffer, Z> mCache = new HashMap<>();

  /**
   * Construct a counter.
   * @param min minimum edge size
   * @param max maximum edge size
   */
  public RegularHypergraphs(final int min, final int max) {
    mMin = min;
    mMax = max;
  }

  // Choose the rest of an edge through the distinguished vertex.
  // Vertices of equal residual degree are interchangeable.
  private Z choose(final int[] d, final int i, final int size, final int step) {
    if (size == mMax || i == d.length) {
      return size >= mMin ? count(d.clone()) : Z.ZERO;
    }
    if (size + d.length - i < mMin) {
      return Z.ZERO;
    }
    int j = i + 1;
    while (j < d.length && d[j] == d[i]) {
      ++j;
    }
    Z sum = choose(d, j, size, step);
    final int limit = Math.min(j - i, mMax - size);
    for (int k = 1; k <= limit; ++k) {
      d[i + k - 1] -= step;
      final Z ways = choose(d, j, size + k, step);
      if (!ways.isZero()) {
        sum = sum.add(k == j - i ? ways : ways.multiply(Binomial.binomial(j - i, k)));
      }
    }
    for (int k = 0; k < limit; ++k) {
      d[i + k] += step;
    }
    return sum;
  }

  private Z count(final int[] d) {
    Arrays.sort(d);
    int i = 0;
    while (i < d.length && d[i] == 0) {
      ++i;
    }
    if (i == d.length) {
      return Z.ONE;
    }
    final IntBuffer key = IntBuffer.wrap(d);
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }
    // Logarithmically differentiate the product of (1 + x_E) over
    // allowed edges E with respect to the first positive vertex.
    // Each incident edge contributes x_E - x_E^2 + x_E^3 - ...
    final int degree = d[i];
    Z sum = Z.ZERO;
    for (int j = 1; j <= degree; ++j) {
      d[i] = degree - j;
      sum = sum.signedAdd((j & 1) != 0, choose(d, i + 1, 1, j));
    }
    d[i] = degree;
    final Z result = sum.divide(degree);
    mCache.put(key, result);
    return result;
  }

  /**
   * Count hypergraphs of a given degree.
   * @param n number of vertices
   * @param degree common degree
   * @return number of hypergraphs
   */
  public Z regular(final int n, final int degree) {
    final int[] d = new int[n];
    Arrays.fill(d, degree);
    return count(d);
  }

  /**
   * Count regular hypergraphs of all degrees, including zero.
   * @param n number of vertices
   * @return number of hypergraphs
   */
  public Z regular(final int n) {
    int max = 0;
    for (int k = mMin; k <= Math.min(n, mMax); ++k) {
      max = Math.addExact(max, Binomial.binomial(n - 1, k - 1).intValueExact());
    }
    // Complementation in the set of permitted edges pairs degrees.
    Z sum = Z.ZERO;
    for (int d = 0; d <= max / 2; ++d) {
      sum = sum.add(regular(n, d).multiply(2 * d == max ? 1 : 2));
    }
    return sum;
  }
}
