package irvine.oeis.a048;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048262 Numbers that aren't the sum of distinct primes of the form 4n+3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048262 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param modulus modulus
   * @param residue residue class
   */
  protected A048262(final int modulus, final int residue) {
    super(1, FINITE, new Z[0]);
    Z sums = Z.ONE;
    for (int p = residue; p <= 256; p += modulus) {
      if (Predicates.PRIME.is(p)) {
        sums = sums.or(sums.shiftLeft(p));
      }
    }
    // Ramare and Rumely, Primes in arithmetic progressions, Theorems 1-2:
    // each of these classes has a prime in (x,2x] for x >= 256. A run
    // of 512 sums therefore extends indefinitely by adding successive primes.
    int run = 0;
    for (int k = 1; run < 512; ++k) {
      if (sums.testBit(k)) {
        ++run;
      } else {
        if (k > 256) {
          throw new IllegalStateException();
        }
        run = 0;
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A048262() {
    this(4, 3);
  }
}
