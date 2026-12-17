package irvine.oeis.a068;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A068183 Largest number without decimal digits equal to 1 whose product of digits gives n!.
 * @author Georg Fischer
 */
public class A068183 extends FiniteSequence {

  /** Construct the sequence. */
  public A068183() {
    super(2, FINITE, new Z[0]);
    // Split every composite digit to maximize length. No digit can supply a factor of 11.
    for (int n = 2; n < 11; ++n) {
      int f = Functions.FACTORIAL.i(n);
      long m = 0;
      for (final int p : new int[] {7, 5, 3, 2}) {
        while (f % p == 0) {
          m = 10 * m + p;
          f /= p;
        }
      }
      add(Z.valueOf(m));
    }
  }
}
