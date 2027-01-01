package irvine.oeis.a095;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095990 Numbers with ordered prime signature (1,2).
 * @author Gregory Morse
 */
public class A095990 extends Sequence1 {

  private final TreeMap<Z, int[]> mQueue = new TreeMap<>();
  private final int[] mExponents;

  /**
   * Construct the sequence.
   * @param exponents exponents in increasing order of the primes
   */
  protected A095990(final int... exponents) {
    mExponents = exponents.clone();
    final int[] indices = new int[exponents.length];
    Z value = Z.ONE;
    for (int i = 0; i < indices.length; ++i) {
      indices[i] = i + 1;
      value = value.multiply(Functions.PRIME.z(i + 1).pow(exponents[i]));
    }
    mQueue.put(value, indices);
  }

  /** Construct the sequence. */
  public A095990() {
    this(1, 2);
  }

  @Override
  public Z next() {
    final Map.Entry<Z, int[]> entry = mQueue.pollFirstEntry();
    final int[] indices = entry.getValue();
    // Invert the unique parent move: decrease the first nonminimal index.
    for (int i = 0; i < indices.length; ++i) {
      final int j = indices[i];
      if (i + 1 == indices.length || j + 1 < indices[i + 1]) {
        final int[] child = indices.clone();
        ++child[i];
        final int e = mExponents[i];
        mQueue.put(entry.getKey().divide(Functions.PRIME.z(j).pow(e)).multiply(Functions.PRIME.z(j + 1).pow(e)), child);
      }
      if (j != i + 1) {
        break;
      }
    }
    return entry.getKey();
  }
}
