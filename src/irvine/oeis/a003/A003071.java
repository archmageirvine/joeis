package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003071 Sorting numbers: maximum number of comparisons for sorting n elements by list merging.
 * @author Sean A. Irvine
 */
public class A003071 extends CachedSequence {

  /** Construct the sequence. */
  public A003071() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int s = index.intValueExact() - 1;
    if (s == 0) {
      return Z.ZERO;
    }
    int a = -1;
    int b = 1;
    while (s % b == 0) {
      b <<= 1;
      ++a;
    }
    return a(s).add(Z.ONE.shiftLeft(a)).add(Integer.bitCount(s) - 1);
  }
}
