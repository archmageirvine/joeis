package irvine.oeis.a122;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A122106 Numbers of the form (1+2n^2+3n^3)/(2n-1).
 * @author Georg Fischer
 */
public class A122106 extends FiniteSequence {

  private static TreeSet<Z> values() {
    final TreeSet<Z> res = new TreeSet<>();
    // Modulo d = 2n - 1, eight times the numerator is congruent to 15.
    for (int d = -15; d <= 15; d += 2) {
      if (15 % d == 0) {
        final int n = (d + 1) / 2;
        res.add(Z.valueOf((1 + n * n * (2 + 3 * n)) / d));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A122106() {
    super(1, FINITE, values());
  }
}
