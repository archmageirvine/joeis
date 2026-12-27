package irvine.oeis.a386;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A386553 Number of 2-colorings of an 3 X 3 X 3 grid, up to rotational symmetry, by the number of black cells.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A386553 extends FiniteSequence {

  // Three cells lie on the rotation axis; the others form cycles of the given length.
  private static Z fixed(final int n, final int length) {
    Z count = Z.ZERO;
    for (int k = 0; k <= 3 && k <= n; ++k) {
      if ((n - k) % length == 0) {
        count = count.add(Binomial.binomial(3, k).multiply(Binomial.binomial(24 / length, (n - k) / length)));
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A386553() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 27; ++n) {
      add(fixed(n, 1).add(fixed(n, 2).multiply(9)).add(fixed(n, 3).multiply(8)).add(fixed(n, 4).multiply(6)).divide(24));
    }
  }
}
