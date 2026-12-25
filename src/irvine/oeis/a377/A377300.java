package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377300 G.f.: Sum_{k&gt;=1} k * x^(k*(7*k - 7 + 2)/2) / (1 - x^k).
 * @author Gregory Morse
 */
public class A377300 extends LambdaSequence {

  /** Construct the sequence. */
  public A377300() {
    super(1, A377300::compute);
  }

  private static Z compute(final long n) {
    long sum = 0;
    for (long k = 1; ; ++k) {
      final long shift = k * (7 * k - 5) / 2;
      if (shift > n) {
        return Z.valueOf(sum);
      }
      if ((n - shift) % k == 0) {
        sum += k;
      }
    }
  }
}
