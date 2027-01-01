package irvine.oeis.a134;

import irvine.math.z.Z;

/**
 * A134412 a(n) = the numerator of (Sum_{k=1..n} 1/A134411(k)).
 * @author Gregory Morse
 */
public class A134412 extends A134411 {

  @Override
  public Z next() {
    super.next();
    return mSum.num();
  }
}
