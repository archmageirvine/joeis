package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A046699 a(1) = a(2) = 1, a(n) = a(n - a(n-1)) + a(n-1 - a(n-2)) if n &gt; 2.
 * @author Sean A. Irvine
 */
public class A046699 extends CachedSequence {

  /** Construct the sequence. */
  public A046699() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ONE;
    }
    return a(n - a(n - 1).intValueExact()).add(a(n - 1 - a(n - 2).intValueExact()));
  }
}
