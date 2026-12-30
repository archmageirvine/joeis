package irvine.oeis.a079;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A079242 Number of associative non-commutative non-anti-associative anti-commutative closed binary operations on a set of order n.
 * @author Gregory Morse
 */
public class A079242 extends Sequence0 {

  private int mN = -1;

  // Since x commutes with x^2, x^2 = x. Then x commutes with xyx, so xyx = x.
  // Hence xyz = xyzxz = xz, and x -> (xe, ex) identifies a rectangular band
  // for any fixed e. Only independent permutations of the rows and columns
  // preserve the product (i,j)(k,l) = (i,l).
  static Z orbitSize(final int n, final int rows) {
    return Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(rows)).divide(Functions.FACTORIAL.z(n / rows));
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    if (++mN > 1) {
      for (final Z d : Jaguar.factor(mN).divisors()) {
        sum = sum.add(orbitSize(mN, d.intValueExact()));
      }
    }
    return sum;
  }
}
