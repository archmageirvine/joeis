package irvine.oeis.a122;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A122107 Numbers of the form (1+2n^2+4n^3)/(n+10).
 * @author Georg Fischer
 */
public class A122107 extends FiniteSequence {

  private static TreeSet<Z> values() {
    final TreeSet<Z> res = new TreeSet<>();
    // Modulo d = n + 10, the numerator reduces to its value at -10.
    for (int d = -3799; d <= 3799; ++d) {
      if (d != 0 && 3799 % d == 0) {
        final long n = d - 10;
        res.add(Z.valueOf((1 + n * n * (2 + 4 * n)) / d));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A122107() {
    super(1, FINITE, values());
  }
}
