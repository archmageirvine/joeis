package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A060582 If the final digit of n in base 3 is the same as a([n/3]) then this digit, otherwise a(n)= mod 3-sum of these two digits, with a(0)=0.
 * @author Sean A. Irvine
 */
public class A060582 extends CachedSequence {

  /** Construct the sequence. */
  public A060582() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    if (n % 3 == a(n / 3).intValue()) {
      return a(n / 3);
    } else {
      return Z.THREE.subtract(a(n / 3).add(n % 3)).mod(Z.THREE);
    }
  }
}
