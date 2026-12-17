package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A008830 Discrete logarithm of n to the base 2 modulo 11.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A008830 extends FiniteSequence {

  // The powers of 2 permute the nonzero residues for these primes.
  protected A008830(final int p) {
    super(1, FINITE, new Z[0]);
    final int[] index = new int[p];
    for (int k = 0, r = 1; k < p - 1; ++k, r = 2 * r % p) {
      index[r] = k;
    }
    for (int k = 1; k < p; ++k) {
      add(Z.valueOf(index[k]));
    }
  }

  /** Construct the sequence. */
  public A008830() {
    this(11);
  }
}
