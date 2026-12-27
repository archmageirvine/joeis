package irvine.oeis.a078;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A078129 Numbers which cannot be written as sum of cubes &gt; 1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A078129 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param ways required number of representations
   * @param primes restrict to primes
   */
  protected A078129(final int ways, final boolean primes) {
    super(1, FINITE, new Z[0]);
    final A078128 counts = new A078128();
    // Above 8*27-8-27, 8 and 27 suffice. Adding 64 gives a second
    // representation since it can be written as either 4^3 or eight 2^3.
    for (int n = 1; n <= 8 * 27 - 8 - 27 + 64 * ways; ++n) {
      if (counts.next().equals(Z.valueOf(ways)) && (!primes || Predicates.PRIME.is(n))) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A078129() {
    this(0, false);
  }
}
