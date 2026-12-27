package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A260751 25 primes in arithmetic progression: a(n) = 6171054912832631 + (n-1)*81737658082080 for n = 1, 2, ..., 25.
 * @author Georg Fischer, Gregory Morse
 */
public class A260751 extends FiniteSequence {

  /** Construct the sequence. */
  public A260751() {
    super(1, FINITE, new Z[0]);
    for (long n = 0; n < 25; ++n) {
      add(Z.valueOf(6171054912832631L + n * 81737658082080L));
    }
  }
}
