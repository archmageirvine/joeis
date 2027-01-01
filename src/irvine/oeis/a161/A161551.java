package irvine.oeis.a161;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002808;
import irvine.oeis.a051.A051885;

/**
 * A161551 The smallest composite number larger than the n-th composite number, which has a sum of digits equal to the n-th composite number.
 * @author Gregory Morse
 */
public class A161551 extends A002808 {

  private final DirectSequence mLeast = DirectSequence.create(0, new A051885());

  @Override
  public Z next() {
    final Z c = super.next();
    Z k = c.compareTo(Z.TEN) < 0 ? c.add(9) : mLeast.a(c);
    while (!Functions.DIGIT_SUM.z(k).equals(c) || k.isProbablePrime()) {
      k = k.add(9);
    }
    return k;
  }
}
