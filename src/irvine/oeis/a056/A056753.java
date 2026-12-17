package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A056753 Only odd numbers occur and for all k there are k numbers between any two successive occurrences of k.
 * @author Sean A. Irvine
 */
public class A056753 extends CachedSequence {

  /** Construct the sequence. */
  public A056753() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    // After Reinhard Zumkeller. Group the steps of size z into
    // blocks of z/2 repetitions, doubling z after each block.
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1) {
      return Z.THREE;
    }
    long start = 1;
    long z = 2;
    while (start + z * z / 2 < n) {
      start += z * z / 2;
      z *= 2;
    }
    final long r = (n - start) % z;
    return r == 0 ? a(start).add(2 * ((n - start) / z)) : a(start + r - z);
  }
}
