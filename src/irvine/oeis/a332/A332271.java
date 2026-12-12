package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332271 a(n) is the smallest positive integer that is not a divisor of the n-th highly composite number (A002182).
 * @author Gregory Morse
 */
public class A332271 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332271() {
    super(new StreamingHighlyCompositeNumbers(), A332271::nondivisor);
  }

  private static Z nondivisor(final Z n) {
    Z least = Z.TWO;
    while (n.mod(least).isZero()) {
      least = least.multiply2();
    }
    // The least nondivisor is a prime power, since otherwise its
    // pairwise coprime prime powers would all be smaller divisors.
    for (int k = 2; ; ++k) {
      final Z p = Functions.PRIME.z(k);
      if (p.compareTo(least) >= 0) {
        return least;
      }
      Z power = p;
      while (power.compareTo(least) < 0 && n.mod(power).isZero()) {
        power = power.multiply(p);
      }
      least = least.min(power);
    }
  }
}
