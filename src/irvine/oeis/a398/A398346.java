package irvine.oeis.a398;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A398346 Numbers with at least two digits, whose second and last digits are nonzero, that divide every number obtained by inserting any number of 0's between their first and second digits.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A398346 extends FiniteSequence {

  /** Construct the sequence. */
  public A398346() {
    super(1, FINITE, new Z[0]);
    // With leading digit a, k divides 9*a*10^m and exceeds a*10^m.
    // The quotient is at most 8, so m >= 4 would leave a trailing zero.
    final TreeSet<Z> values = new TreeSet<>();
    for (int place = 10; place <= 1000; place *= 10) {
      for (int a = 1; a <= 9; ++a) {
        final int t = 9 * a * place;
        for (int d = 1; d <= 8; ++d) {
          final int k = t / d;
          if (t % d == 0 && k / place == a && k / (place / 10) % 10 != 0 && k % 10 != 0) {
            values.add(Z.valueOf(k));
          }
        }
      }
    }
    values.forEach(this::add);
  }
}
