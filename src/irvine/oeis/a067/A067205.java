package irvine.oeis.a067;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A067205 Least numbers with n = digital root = number of prime factors.
 * @author Georg Fischer
 */
public class A067205 extends FiniteSequence {

  /** Construct the sequence. */
  public A067205() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      long k = n;
      while (Functions.BIG_OMEGA.i(k) != n) {
        k += 9;
      }
      add(Z.valueOf(k));
    }
  }
}
