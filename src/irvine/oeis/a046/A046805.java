package irvine.oeis.a046;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A046805 If n=sum a_i b_i, (a_i,b_i positive integers) then a(n)=max value of min(all a_i and b_i).
 * @author Sean A. Irvine
 */
public class A046805 extends CachedSequence {

  // After Robert Israel

  /** Construct the sequence. */
  public A046805() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    final int s = Functions.SQRT.i(n);
    if (s * s == n) {
      return Z.valueOf(s);
    }
    int vMax = 1;
    for (int a = s; a > vMax; --a) {
      for (int b = a; b <= n / a; ++b) {
        final int k = n - a * b;
        final int v = k == 0 ? a : Math.min(a, a(k).intValueExact());
        if (v > vMax) {
          vMax = v;
        }
      }
    }
    return Z.valueOf(vMax);
  }
}
