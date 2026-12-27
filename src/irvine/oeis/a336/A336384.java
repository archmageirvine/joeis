package irvine.oeis.a336;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A336384 Numbers of the form k = x*y where phi(k) = 3*(phi(x) + phi(y)).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A336384 extends FiniteSequence {

  /** Construct the sequence. */
  public A336384() {
    super(1, FINITE, new int[0]);
    // Write a = phi(x) <= b = phi(y), s = 3 phi(gcd(x,y))/gcd(x,y).
    // Then ab = s(a+b), so s < a <= 2s <= 6. For a >= 4, b <= 12.
    // For a = 1 or 2, x is 1, 2, 3, 4 or 6, so s is 1, 3/2, 2 or 3 and b <= 6.
    // Use n <= 2 phi(n)^2 for both ranges.
    final TreeSet<Integer> terms = new TreeSet<>();
    for (int x = 1; x <= 2 * 6 * 6; ++x) {
      final int a = Functions.PHI.i(x);
      if (a <= 6) {
        for (int y = 1; y <= 2 * 12 * 12; ++y) {
          if (Functions.PHI.i(x * y) == 3 * (a + Functions.PHI.i(y))) {
            terms.add(x * y);
          }
        }
      }
    }
    for (final int n : terms) {
      add(Z.valueOf(n));
    }
  }
}
