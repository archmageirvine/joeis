package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A394319 a(n) = (2*n)! * [x^(2*n)] (C(x)'' - 2*x*C(x)' - C(x)) / 2, where C(x) satisfies C(x) = cosh( Integral C(x)^3 dx ).
 * @author Gregory Morse
 */
public class A394319 extends Sequence0 {

  private final A394318 mTriangle = new A394318();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z result = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final Z term = mTriangle.next();
      if (k == 1) {
        result = term;
      }
    }
    return result;
  }
}
