package irvine.oeis.a374;

import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.SortedRows;

/**
 * A374801 Irregular table T(n, k), n &gt; 0, k = 1..A048691(n), read by rows; the n-th row lists the numbers m such that A003990(m) = n.
 * @author Gregory Morse
 */
public class A374801 extends SortedRows {

  private final boolean mProduct;

  protected A374801(final boolean product) {
    super(1);
    mProduct = product;
  }

  /** Construct the sequence. */
  public A374801() {
    this(false);
  }

  private static Z index(final Z x, final Z y) {
    final Z d = x.add(y).subtract(2);
    return d.multiply(d.add(1)).divide2().add(x);
  }

  @Override
  protected void row(final int n, final List<Z> row) {
    final Z[] divisors = Jaguar.factor(n).divisors();
    for (final Z x : divisors) {
      if (mProduct) {
        row.add(index(x, Z.valueOf(n).divide(x)));
      } else {
        for (final Z y : divisors) {
          if (x.lcm(y).equals(Z.valueOf(n))) {
            row.add(index(x, y));
          }
        }
      }
    }
  }
}
