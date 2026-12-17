package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A058939 The elliptic divisibility sequence associated to the rational point of smallest known global height for rational elliptic curves: the curve is [ 0,0,0,-412,3316 ] and the point is [ -18,70 ].
 * @author Sean A. Irvine
 */
public class A058939 extends CachedSequence {

  private static final long[] SMALL = {0, 1, 140, -1372000, -268912000000L};

  /** Construct the sequence. */
  public A058939() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < SMALL.length) {
      return Z.valueOf(SMALL[n]);
    }
    final int m = n / 2;
    if ((n & 1) == 1) {
      return a(m + 2).multiply(a(m).pow(3)).subtract(a(m - 1).multiply(a(m + 1).pow(3)));
    } else {
      return a(m + 2).multiply(a(m - 1).square()).subtract(a(m - 2).multiply(a(m + 1).square())).multiply(a(m)).divide(a(2));
    }
  }
}
