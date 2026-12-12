package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;

/**
 * A210618 Highly composite numbers (A002182) that lack a prime factor that the previous HCN has.
 * @author Gregory Morse
 */
public class A210618 extends StreamingHighlyCompositeNumbers {

  @Override
  public Z next() {
    while (true) {
      final Z previous = largestPrime();
      final Z n = super.next();
      if (largestPrime().compareTo(previous) < 0) {
        return n;
      }
    }
  }
}
