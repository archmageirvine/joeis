package irvine.oeis.a078;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A078474 a(1)=a(2)=a(3)=1, a(n)=n-a(a(n-1))-a(a(n-2))-a(a(n-3)).
 * @author Sean A. Irvine
 */
public class A078474 extends CachedSequence {

  /** Construct the sequence. */
  public A078474() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 4) {
      return Z.ONE;
    }
    return Z.valueOf(n).subtract(a(a(n - 1).intValueExact())).subtract(a(a(n - 2).intValueExact())).subtract(a(a(n - 3).intValueExact()));
  }
}
