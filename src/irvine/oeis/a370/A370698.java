package irvine.oeis.a370;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A370698 Rectangular array, read by antidiagonals: row n consists of the numbers m whose binary representation has exactly n runs.
 * @author Gregory Morse
 */
public class A370698 extends LambdaTriangle {

  // Number of suffixes with the given number of changes, following a fixed digit.
  private static Z count(final int base, final int length, final int changes) {
    return changes < 0 || changes > length ? Z.ZERO : Binomial.binomial(length, changes).multiply(Z.valueOf(base - 1).pow(changes));
  }

  private static Z unrank(final int base, final int leading, final int changes, final int rank) {
    int length = changes;
    Z index = Z.valueOf(rank);
    while (true) {
      final Z block = count(base, length, changes).multiply(leading == 0 ? base - 1 : 1);
      if (index.compareTo(block) < 0) {
        break;
      }
      index = index.subtract(block);
      ++length;
    }
    Z result = Z.ZERO;
    int previous = -1;
    int remaining = changes;
    for (int k = length; k >= 0; --k) {
      for (int d = k == length ? Math.max(1, leading) : 0; d < base; ++d) {
        final int r = previous < 0 || previous == d ? remaining : remaining - 1;
        final Z block = count(base, k, r);
        if (index.compareTo(block) < 0) {
          result = result.multiply(base).add(d);
          previous = d;
          remaining = r;
          break;
        }
        index = index.subtract(block);
      }
    }
    return result;
  }

  protected A370698(final int base, final int leading) {
    super(1, (n, k) -> unrank(base, leading, k, n - k));
  }

  /** Construct the sequence. */
  public A370698() {
    this(2, 1);
  }
}
