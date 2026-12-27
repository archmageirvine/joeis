package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a005.A005153;

/**
 * A322371 a(n) is the least practical number that is divisible by prime(n).
 * @author Gregory Morse
 */
public class A322371 extends Sequence1 {

  private final Sequence mPrimes = new A000040();
  private final Sequence mPractical = new A005153();
  private Z mK = mPractical.next();
  private Z mLimit = Z.TWO;

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    while (p.compareTo(mLimit) > 0) {
      mK = mPractical.next();
      mLimit = Functions.SIGMA1.z(mK).add(1);
    }
    return p.multiply(mK);
  }
}
