package irvine.oeis.a053;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A053756 a(n)=a(a(n-3))+a(n-a(n-3)) if n&gt;2 otherwise a(n)=1.
 * @author Sean A. Irvine
 */
public class A053756 extends CachedSequence {

  /** Construct the sequence. */
  public A053756() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 2) {
      return Z.ONE;
    }
    final int t = a(n - 3).intValueExact();
    return a(t).add(a(n - t));
  }
}
