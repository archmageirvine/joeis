package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A326833 Numbers whose sum of digits is a power of 10.
 * @author Gregory Morse
 */
public class A326833 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    while (true) {
      // Skip a decimal block only when no suffix can give a power of 10.
      Z prefix = mN;
      Z place = Z.ONE;
      long sum = Functions.DIGIT_SUM.l(prefix);
      long capacity = 0;
      while (true) {
        long target = 1;
        while (target < sum) {
          target *= 10;
        }
        if (target <= sum + capacity) {
          if (place.isOne()) {
            return mN;
          }
          place = place.divide(10);
          mN = mN.divide(place).add(1).multiply(place);
          break;
        }
        final Z[] qr = prefix.divideAndRemainder(Z.TEN);
        sum -= qr[1].longValue();
        prefix = qr[0];
        place = place.multiply(10);
        capacity += 9;
      }
    }
  }
}
