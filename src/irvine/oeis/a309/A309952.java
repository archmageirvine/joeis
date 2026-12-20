package irvine.oeis.a309;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A309952 XOR contraction of binary representation of n.
 * @author Georg Fischer
 */
public class A309952 extends CachedSequence {

  // a(0) = 0, a(4n) = 2*a(n), a(4n+1) = 2*a(n)+1, a(4n+2) = 2*a(n)+1, a(4n+3) = 2*a(n)

  /** Construct the sequence. */
  public A309952() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    } else {
      switch (n % 4) {
        case 0:
        case 3:
          return a(n / 4).multiply2();
        default:
          return a(n / 4).multiply2().add(1);
      }
    }
  }
}
