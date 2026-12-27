package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A303704 Numbers k such that all coprime quadratic residues modulo k are squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A303704 extends FiniteSequence {

  /** Construct the sequence. */
  public A303704() {
    super(1, FINITE, new int[0]);
    // Jianing Song's bound in A303704.
    for (int k = 1; k <= 130729; ++k) {
      if (is(k)) {
        add(Z.valueOf(k));
      }
    }
  }

  private static boolean is(final int k) {
    // Smaller representatives give ordinary squares; x and k-x give the same residue.
    for (long x = Functions.SQRT.i(k) + 1; 2 * x <= k; ++x) {
      final long r = x * x % k;
      final long s = Functions.SQRT.l(r);
      if (s * s != r && Functions.GCD.l(r, k) == 1) {
        return false;
      }
    }
    return true;
  }
}
