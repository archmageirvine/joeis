package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A187924 a(n) is the smallest multiple of n such that a(n) ends with n and S(a(n))=n where S(m) is the sum of the base ten digits of m, or 0 if no such a(n) exists.
 * @author Gregory Morse
 */
public class A187924 extends DigitConstrainedMultiple {

  private int mN = 0;

  /** Construct the sequence. */
  public A187924() {
    super(1, Mode.EXACT_SUM);
  }

  @Override
  public Z next() {
    mN = Math.incrementExact(mN);
    final Z n = Z.valueOf(mN);
    final int sum = mN - Functions.DIGIT_SUM.i(mN);
    if (sum == 0) {
      return n;
    }
    final Z scale = Z.TEN.pow(Functions.DIGIT_LENGTH.i(mN));
    final int modulus = n.divide(n.gcd(scale)).intValueExact();
    final Z prefix = multiple(modulus, 0b1111111111, sum);
    return prefix.signum() < 0 ? Z.ZERO : prefix.multiply(scale).add(n);
  }
}
