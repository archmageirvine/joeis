package irvine.oeis.a283;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A283931 Numbers m such that tau(2^m) = tau(2^m + 1).
 * @author Georg Fischer
 */
public class A283931 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mM = -1;

  private boolean matches(final long m) {
    Z n = Z.ONE.shiftLeft(m).add(1);
    long target = m + 1;
    // Remove small prime powers first. Their divisor counts must divide m+1.
    for (long p = 3; p < 1000 && !n.isOne(); p = mPrime.nextPrime(p)) {
      if (n.mod(p) == 0) {
        long count = 1;
        do {
          n = n.divide(p);
          ++count;
        } while (n.mod(p) == 0);
        if (target % count != 0) {
          return false;
        }
        target /= count;
      }
    }
    // A divisor count is odd precisely for a square.
    return n.isSquare() == ((target & 1) != 0) && Functions.SIGMA0.z(n).equals(Z.valueOf(target));
  }

  @Override
  public Z next() {
    // For positive even m, 2^m+1 lies strictly between successive squares.
    do {
      mM += 2;
    } while (!matches(mM));
    return Z.valueOf(mM);
  }
}
