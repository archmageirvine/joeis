package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A033541 Number of irreducible exceptional curves of first kind on del Pezzo surface of degree 9-n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A033541 extends FiniteSequence {

  // Adjunction and self-intersection determine the two sums of the multiplicities.
  private static int multiplicities(final int n, final int sum, final int squares) {
    if (n == 0) {
      return sum == 0 && squares == 0 ? 1 : 0;
    }
    if (sum * sum > n * squares || sum > squares) {
      return 0;
    }
    int count = 0;
    for (int m = 0; m <= sum && m * m <= squares; ++m) {
      count += multiplicities(n - 1, sum - m, squares - m * m);
    }
    return count;
  }

  /** Construct the sequence. */
  public A033541() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 8; ++n) {
      // The n exceptional divisors plus strict transforms of degree d curves.
      // Cauchy bounds (3d-1)^2 <= n(d^2+1), hence d <= 7 for n <= 8.
      int count = n;
      for (int d = 1; d <= 7; ++d) {
        count += multiplicities(n, 3 * d - 1, d * d + 1);
      }
      add(Z.valueOf(count));
    }
  }
}
