package irvine.oeis.a373;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373515 Numbers k, divisible by 2 but not by 4, such that rad(k) is primorial.
 * @author Gregory Morse
 */
public class A373515 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final Fast mPrime = new Fast();

  /** Construct the sequence. */
  public A373515() {
    mPending.add(Z.TWO);
  }

  @Override
  public Z next() {
    final Z n = mPending.pollFirst();
    // Increase any odd prime exponent, or introduce the first missing prime.
    for (long p = 3; ; p = mPrime.nextPrime(p)) {
      mPending.add(n.multiply(p));
      if (n.mod(p) != 0) {
        return n;
      }
    }
  }
}
