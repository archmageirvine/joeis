package irvine.oeis.a343;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A343481 a(n) is the sum of all digits of n in every prime base 2 &lt;= p &lt;= n.
 * @author Gregory Morse
 */
public class A343481 extends AbstractSequence {

  private final Fast mPrime = new Fast();
  private long mN = 1;

  /** Construct the sequence. */
  public A343481() {
    super(2);
  }

  @Override
  public Z next() {
    ++mN;
    long sum = 0;
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      sum += Functions.DIGIT_SUM.l(p, mN);
    }
    return Z.valueOf(sum);
  }
}
