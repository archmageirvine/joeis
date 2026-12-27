package irvine.oeis.a001;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A001293 Leech triangle: k-th number (0 &lt;= k &lt;= n) in n-th row (0 &lt;= n) is number of octads in S(5,8,24) containing k given points and missing n-k given points.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001293 extends FiniteSequence {

  // Fix an octad (hexad for v = 12). Count blocks containing
  // specified points of this set, then exclude the other points
  // by successive differences.
  private static List<Z> triangle(final int v, final int size, final int weight) {
    final Z[] counts = new Z[size + 1];
    final Z blocks = Binomial.binomial(v, 5).divide(Binomial.binomial(size, 5));
    // The extended binary Golay code has weights 0, 8, 12, 16, 24.
    final Z total = weight == size ? blocks : Z.ONE.shiftLeft(12).subtract(2).subtract(blocks.multiply2());
    for (int k = 0; k <= 5; ++k) {
      counts[k] = total.multiply(Binomial.binomial(weight, k)).divide(Binomial.binomial(v, k));
    }
    for (int k = 6; k <= size; ++k) {
      // Only the fixed Steiner block contains six given points.
      // A dodecad meeting the octad in >= 5 points meets it in
      // exactly six (take their symmetric difference). Hence each
      // five-set extends in one of three ways, equally often.
      counts[k] = weight == size ? Z.ONE : k == 6 ? counts[5].divide(3) : Z.ZERO;
    }
    final List<Z> res = new ArrayList<>();
    for (int n = 0; n <= size; ++n) {
      final Z[] row = new Z[n + 1];
      row[n] = counts[n];
      for (int k = n - 1; k >= 0; --k) {
        row[k] = res.get(n * (n - 1) / 2 + k).subtract(row[k + 1]);
      }
      Collections.addAll(res, row);
    }
    return res;
  }

  protected A001293(final int v, final int size, final int weight) {
    super(0, FINITE, triangle(v, size, weight));
  }

  /** Construct the sequence. */
  public A001293() {
    this(24, 8, 8);
  }
}
