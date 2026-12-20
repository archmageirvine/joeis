package irvine.oeis.a068;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A068184 Smallest number whose product of digits equals n!.
 * @author Georg Fischer
 */
public class A068184 extends FiniteSequence {

  /** Construct the sequence. */
  public A068184() {
    super(0, FINITE, new Z[0]);
    // No decimal digit has a prime factor greater than 7.
    int factorial = 1;
    for (int n = 0; n < 11; ++n) {
      factorial *= Math.max(1, n);
      int r = factorial;
      final StringBuilder digits = new StringBuilder();
      for (int d = 9; d >= 2; --d) {
        while (r % d == 0) {
          digits.append(d);
          r /= d;
        }
      }
      add(digits.length() == 0 ? Z.ONE : new Z(digits.reverse().toString()));
    }
  }
}
