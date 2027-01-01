package irvine.oeis.a375;

import irvine.math.z.Z;

/**
 * A375524 a(n) = denominator of Sum_{i=1..n} 1/A171397(i).
 * @author Gregory Morse
 */
public class A375524 extends A375523 {

  @Override
  public Z next() {
    super.next();
    return mSum.den();
  }
}
