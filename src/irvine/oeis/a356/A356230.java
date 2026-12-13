package irvine.oeis.a356;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356230 The a(n)-th composition in standard order is the sequence of lengths of maximal gapless submultisets of the prime indices of n.
 * @author Gregory Morse
 */
public class A356230 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A356230() {
    super(new A000027(), A356230::groups);
  }

  private static Z groups(final Z n) {
    final int[] primes = CompositionParts.primeIndices(n);
    final int[] sizes = new int[primes.length];
    int count = 0;
    int start = 0;
    for (int j = 1; j < primes.length; ++j) {
      if (primes[j] - primes[j - 1] > 1) {
        sizes[count++] = j - start;
        start = j;
      }
    }
    if (primes.length > 0) {
      sizes[count++] = primes.length - start;
    }
    return CompositionParts.rank(Arrays.copyOf(sizes, count));
  }
}
