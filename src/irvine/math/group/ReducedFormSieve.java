package irvine.math.group;

/**
 * Block sieve of reduced positive definite binary quadratic forms.
 * @author Gregory Morse
 */
public final class ReducedFormSieve {

  private ReducedFormSieve() { }

  /**
   * Count forms, including imprimitive forms.
   * @param start first index
   * @param length number of indices
   * @param odd use discriminant -k rather than -4k, counting only odd discriminants
   * @return counts by index k starting at start
   */
  public static int[] counts(final long start, final int length, final boolean odd) {
    // Both signs of b count except on the boundary of |b| <= a <= c.
    final int[] h = new int[length];
    final long end = start + length;
    final int factor = odd ? 4 : 1;
    for (long a = 1; 3 * a * a * factor < 4 * end; ++a) {
      final int step = Math.toIntExact(factor * a);
      for (long b = odd ? 1 : 0; b <= a; b += 2) {
        // With c = a, k = 4ac - b^2 for odd discriminants,
        // k = ac - (b/2)^2 for even ones. Each increment of c adds step.
        long pos = step * a - (odd ? b * b : b * b / 4) - start;
        if (pos >= length) {
          continue;
        }
        if (pos < 0) {
          pos = Math.floorMod(pos, step);
        } else {
          ++h[(int) pos];
          pos += step;
        }
        final int weight = b == 0 || b == a ? 1 : 2;
        for (int i = (int) pos; i < length; i += step) {
          h[i] += weight;
        }
      }
    }
    return h;
  }
}
