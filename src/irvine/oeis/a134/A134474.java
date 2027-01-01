package irvine.oeis.a134;

import irvine.math.z.Z;

/**
 * A134474 a(n) = numerator of Sum_{k=1..n} 1/A134473(k).
 * @author Gregory Morse
 */
public class A134474 extends A134473 {

  @Override
  public Z next() {
    super.next();
    return mSum.num();
  }
}
