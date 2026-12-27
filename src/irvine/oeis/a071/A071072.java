package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A071072 Minimal "multiples of 4" set in base 10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A071072 extends FiniteSequence {

  /**
   * Construct the minimal digit subsequences divisible by a given modulus.
   * @param modulus modulus
   * @param limit exclusive bound
   */
  protected A071072(final int modulus, final int limit) {
    super(1, FINITE, new Z[0]);
    final boolean[] contains = new boolean[limit];
    for (int k = 0; k < limit; ++k) {
      // Deleting digits reduces the number, so all shorter subsequences are known.
      if (k >= 10) {
        for (int p = 1; p <= k; p *= 10) {
          contains[k] |= contains[k / p / 10 * p + k % p];
        }
      }
      if (!contains[k] && k % modulus == 0) {
        add(Z.valueOf(k));
        contains[k] = true;
      }
    }
  }

  /** Construct the sequence. */
  public A071072() {
    // Only the last two digits matter modulo 4.
    this(4, 100);
  }
}
