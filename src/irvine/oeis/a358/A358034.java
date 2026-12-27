package irvine.oeis.a358;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A358034 Numbers k such that A234575(k,s) = s^2 where s = A007953(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A358034 extends FiniteSequence {

  /** Construct the sequence. */
  public A358034() {
    super(1, FINITE, new int[0]);
    // With digit sum s and remainder r, k = s^3 - (s-1)r.
    // For d >= 7 digits, 10^(d-1) > (9d)^3, so d <= 6.
    final TreeSet<Integer> terms = new TreeSet<>();
    for (int s = 1; s <= 9 * 6; ++s) {
      for (int r = 0; r < s; ++r) {
        final int k = s * s * s - (s - 1) * r;
        if (Functions.DIGIT_SUM.i(k) == s) {
          terms.add(k);
        }
      }
    }
    for (final int n : terms) {
      add(Z.valueOf(n));
    }
  }
}
