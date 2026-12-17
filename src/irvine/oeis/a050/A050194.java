package irvine.oeis.a050;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050194 a(n)=a(n-1)+a(n-2)-d, where d=a(n/4) if 4 divides n, else d=0; 2 initial terms.
 * @author Sean A. Irvine
 */
public class A050194 extends CachedSequence {

  /** Construct the sequence. */
  public A050194() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ONE;
    } else if ((n & 3) == 0) {
      return a(n - 1).add(a(n - 2)).subtract(a(n / 4));
    } else {
      return a(n - 1).add(a(n - 2));
    }
  }
}
