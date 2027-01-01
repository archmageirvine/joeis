package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A272355 Numbers of the form Fibonacci(12n)/(144n).
 * @author Gregory Morse
 */
public class A272355 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z[] qr = Functions.FIBONACCI.z(12 * ++mN).divideAndRemainder(Z.valueOf(144 * mN));
      if (qr[1].isZero()) {
        return qr[0];
      }
    }
  }
}
