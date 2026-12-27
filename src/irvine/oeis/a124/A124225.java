package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A124225 Numbers k such that the sum of the first k primes is prime and the sum of the squares of the first k primes is also prime.
 * @author Gregory Morse
 */
public class A124225 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private long mN = 0;
  private Z mSum = Z.ZERO;
  private Z mSquares = Z.ZERO;

  @Override
  public Z next() {
    do {
      ++mN;
      final Z p = mPrimes.next();
      mSum = mSum.add(p);
      mSquares = mSquares.add(p.square());
    } while (!mSum.isProbablePrime() || !mSquares.isProbablePrime());
    return Z.valueOf(mN);
  }
}
