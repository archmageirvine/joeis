package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Partitions into parts of given sizes, with repeated sizes denoting distinct colors.
 * @author Gregory Morse
 */
public class RestrictedPartitionSequence extends GeneratingFunctionSequence {

  private static Z[] denominator(final int[] parts) {
    final Z[] den = new Z[1 + Arrays.stream(parts).sum()];
    Arrays.fill(den, Z.ZERO);
    den[0] = Z.ONE;
    int degree = 0;
    for (final int part : parts) {
      // Multiply by 1 - x^part in place.
      for (int k = degree; k >= 0; --k) {
        den[k + part] = den[k + part].subtract(den[k]);
      }
      degree += part;
    }
    return den;
  }

  /**
   * Construct the sequence.
   * @param parts positive part sizes
   */
  public RestrictedPartitionSequence(final int... parts) {
    super(0, new Z[] {Z.ONE}, denominator(parts));
  }
}
