package irvine.oeis.a157;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A157048 a(n) = the smallest integer &gt; p(n) that is coprime to (p(n+1)-p(n)), where p(n) is the n-th prime.
 * @author Gregory Morse
 */
public class A157048 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mStep;
  private long mP = 2;

  /**
   * Construct the sequence.
   * @param step search direction within the prime gap
   */
  protected A157048(final int step) {
    mStep = step;
  }

  /** Construct the sequence. */
  public A157048() {
    this(1);
  }

  @Override
  public Z next() {
    final long p = mP;
    mP = mPrime.nextPrime(p);
    long k = mStep > 0 ? p : mP;
    do {
      k += mStep;
    } while (Functions.GCD.l(k, mP - p) != 1);
    return Z.valueOf(k);
  }
}
