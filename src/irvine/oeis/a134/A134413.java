package irvine.oeis.a134;

import irvine.math.z.Z;

/**
 * A134413 a(n) = the denominator of (Sum_{k=1..n} 1/A134411(k)).
 * @author Gregory Morse
 */
public class A134413 extends A134411 {

  @Override
  public Z next() {
    super.next();
    return mSum.den();
  }
}
