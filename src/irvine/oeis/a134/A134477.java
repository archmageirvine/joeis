package irvine.oeis.a134;

import irvine.math.z.Z;

/**
 * A134477 a(n) = denominator of Product_{j=1..n} 1/(1 + 1/A134473(j)).
 * @author Gregory Morse
 */
public class A134477 extends A134476 {

  @Override
  public Z next() {
    super.next();
    return mProduct.den();
  }
}
