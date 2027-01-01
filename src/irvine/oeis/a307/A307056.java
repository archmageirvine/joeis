package irvine.oeis.a307;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;

/**
 * A307056 Row n = digits of A025487(n) in primorial base.
 * @author Gregory Morse
 */
public class A307056 extends Sequence1 {

  private final A025487 mSeq = new A025487();
  private final Fast mPrime = new Fast();
  private final Deque<Z> mDigits = new ArrayDeque<>();

  @Override
  public Z next() {
    if (mDigits.isEmpty()) {
      Z n = mSeq.next();
      for (long p = 2; !n.isZero(); p = mPrime.nextPrime(p)) {
        mDigits.push(Z.valueOf(n.mod(p)));
        n = n.divide(p);
      }
    }
    return mDigits.pop();
  }
}
