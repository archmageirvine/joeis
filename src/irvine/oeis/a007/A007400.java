package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A007400 Continued fraction for Sum_{n&gt;=0} 1/2^(2^n) = 0.8164215090218931...
 * @author Sean A. Irvine
 */
public class A007400 extends CachedSequence {

  // After Robert Israel

  /** Construct the sequence. */
  public A007400() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    switch (n) {
      case 0:
        return Z.ZERO;
      case 1:
        return Z.ONE;
      case 2:
        return Z.FOUR;
      default:
        switch (n & 7) {
          case 0:
          case 3:
            return Z.TWO;
          case 4:
          case 7:
            return Z.FOUR;
          case 1:
            return a((n + 1) / 2);
          case 2:
            return a((n + 2) / 2);
          default:
            final int n16 = n & 15;
            if (n16 == 5 || n16 == 14) {
              return Z.FOUR;
            } else {
              return Z.SIX;
            }
        }
    }
  }
}
