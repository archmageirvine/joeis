package irvine.oeis.a066;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A066693 Integers whose cube root equals their number of divisors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A066693 extends FiniteSequence {

  /** Construct the sequence. */
  public A066693() {
    super(1, FINITE, new Z[0]);
    // tau(k^3)/k is the product of (3e+1)/p^e. Only 2 and 3
    // can contribute factors > 1, at most 2 and 4/3 respectively.
    // Thus p <= 7, with exponents at most 4, 2, 1, 1.
    for (long k = 1; k <= 16 * 9 * 5 * 7; ++k) {
      final long cube = k * k * k;
      if (Functions.SIGMA0.l(cube) == k) {
        add(Z.valueOf(cube));
      }
    }
  }
}
