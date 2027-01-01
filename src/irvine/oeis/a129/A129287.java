package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A129287 Number of Harshad numbers between 10^n and 10^n + 100.
 * @author Gregory Morse
 */
public class A129287 extends AbstractSequence {

  private int mN = 2;

  /** Construct the sequence. */
  public A129287() {
    super(3);
  }

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (int k = 0; k <= 100; ++k) {
      final long d = 1 + Functions.DIGIT_SUM.l(k);
      if ((Z.TEN.modPow(Z.valueOf(mN), Z.valueOf(d)).longValue() + k) % d == 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
