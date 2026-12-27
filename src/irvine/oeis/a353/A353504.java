package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A353504 Number of integer partitions of n whose product is less than the product of their multiplicities.
 * @author Gregory Morse
 */
public class A353504 extends Sequence0 {

  private final boolean mGreater;
  private int mN = -1;

  protected A353504(final boolean greater) {
    mGreater = greater;
  }

  /** Construct the sequence. */
  public A353504() {
    this(false);
  }

  // Leave the ones until last. Every new part k >= 2 with multiplicity
  // r increases the ratio of the two products by k^r/r >= k.
  private Z count(final int n, final int min, final Z num, final Z den) {
    final Z bound = den.multiply(Math.max(1, n));
    Z sum = num.compareTo(bound) < (mGreater ? 1 : 0) ? Z.ONE : Z.ZERO;
    for (int k = min; k <= n && num.multiply(k).compareTo(bound) <= 0; ++k) {
      Z product = num;
      for (int r = 1; r <= n / k; ++r) {
        product = product.multiply(k);
        if (product.compareTo(bound.multiply(r)) > 0) {
          break;
        }
        sum = sum.add(count(n - r * k, k + 1, product, den.multiply(r)));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    final Z t = count(++mN, 2, Z.ONE, Z.ONE);
    return mGreater ? Functions.PARTITIONS.z(mN).subtract(t) : t;
  }
}
