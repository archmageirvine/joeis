package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.a007.A007908;

/**
 * A072725 Integers which are exactly the concatenation of the first m numbers (A007908) divided by their sum (A000217 = m*(m+1)/2).
 * @author Georg Fischer
 */
public class A072725 extends A007908 {

  @Override
  public Z next() {
    while (true) {
      final Z value = super.next();
      final Z[] qr = value.divideAndRemainder(Z.valueOf(mN).multiply(mN + 1).divide2());
      if (qr[1].isZero()) {
        return qr[0];
      }
    }
  }
}
