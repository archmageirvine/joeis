package irvine.oeis.a367;

import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A367226 Numbers m whose prime indices have a nonnegative linear combination equal to bigomega(m).
 * @author Gregory Morse
 */
public class A367226 extends FilterSequence {

  static boolean hasCombination(final Z n) {
    final Z[] parts = PrimeIndexProfiles.parts(n);
    final int total = parts.length;
    final boolean[] bits = new boolean[total + 1];
    bits[0] = true;
    for (final Z p : parts) {
      if (p.compareTo(total) <= 0) {
        final int k = p.intValueExact();
        for (int i = k; i <= total; ++i) {
          bits[i] |= bits[i - k];
        }
      }
    }
    return bits[total];
  }

  /** Construct the sequence. */
  public A367226() {
    super(1, new A000027(), A367226::hasCombination);
  }
}
