package irvine.oeis.a189;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A189816 a(3*k-2)=0, a(3*k-1)=1-a(k), a(3*k)=1-a(k); k&gt;0, a(1)=0.
 * @author Georg Fischer
 */
public class A189816 extends CachedSequence {

  /** Construct the sequence. */
  public A189816() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0 || n % 3 == 1) {
      return Z.ZERO;
    } else {
      return Z.ONE.subtract(a((n + 1) / 3));
    }
  }
}
