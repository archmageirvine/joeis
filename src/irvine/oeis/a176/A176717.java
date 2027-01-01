package irvine.oeis.a176;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001358;

/**
 * A176717 Numbers n such that sum of digits of all distinct prime factors of n-th semiprime = sum of digits of all distinct prime factors of (n+1)-th semiprime.
 * @author Gregory Morse
 */
public class A176717 extends Sequence1 {

  private final A001358 mSemiprimes = new A001358();
  private long mN = 0;
  private long mSum = 0;

  private long sum() {
    long sum = 0;
    for (final Z p : Jaguar.factor(mSemiprimes.next()).toZArray()) {
      sum += Functions.DIGIT_SUM.l(p);
    }
    return sum;
  }

  @Override
  public Z next() {
    if (mN == 0) {
      mSum = sum();
    }
    long prev;
    do {
      ++mN;
      prev = mSum;
      mSum = sum();
    } while (mSum != prev);
    return Z.valueOf(mN);
  }
}
