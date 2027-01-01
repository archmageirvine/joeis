package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A096983 a(n) is the smallest prime whose base-n digits add up to a composite number.
 * @author Gregory Morse
 */
public class A096983 extends Sequence2 {

  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    Z p = Z.ONE;
    while (true) {
      p = Functions.NEXT_PRIME.z(p);
      final Z s = Functions.DIGIT_SUM.z(mN, p);
      if (s.compareTo(Z.ONE) > 0 && !s.isProbablePrime()) {
        return p;
      }
    }
  }
}
