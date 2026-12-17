package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A046702 a(n)=a(n-a(n-1))+a(n-1-a(n-2))+a(n-2-a(n-3)), n&gt;3. a(1)=a(2)=a(3)=1.
 * @author Sean A. Irvine
 */
public class A046702 extends CachedSequence {

  private int mNext = 1;

  /** Construct the sequence. */
  public A046702() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    while (mNext < n) {
      a(mNext);
    }
    mNext = n + 1;
    if (n <= 3) {
      return Z.ONE;
    }
    return a(n - a(n - 1).intValueExact()).add(a(n - 1 - a(n - 2).intValueExact())).add(a(n - 2 - a(n - 3).intValueExact()));
  }
}
