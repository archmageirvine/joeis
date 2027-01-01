package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307315 Primes p such that p + A007953(p) is the square of a prime.
 * @author Gregory Morse
 */
public class A307315 extends Sequence1 {

  private Z mPrime = Z.ONE;
  private Z mSquare = Z.ZERO;
  private long mDelta = 0;

  @Override
  public Z next() {
    while (true) {
      if (mDelta <= 0) {
        mPrime = Functions.NEXT_PRIME.z(mPrime);
        mSquare = mPrime.square();
        final long bound = 9L * mSquare.toString().length();
        // p is congruent to its digit sum modulo 9, so twice the sum is congruent to the square.
        mDelta = bound - (4 * mSquare.mod(9)) % 9;
      }
      final long d = mDelta;
      mDelta -= 9;
      final Z p = mSquare.subtract(d);
      if (p.signum() > 0 && Functions.DIGIT_SUM.l(p) == d && p.isProbablePrime()) {
        return p;
      }
    }
  }
}
