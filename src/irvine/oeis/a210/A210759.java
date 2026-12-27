package irvine.oeis.a210;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A210759 Primes less than 10000 sorted lexicographically in decimal representation.
 * @author Gregory Morse
 */
public class A210759 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final int mLimit;
  private int mN = 0;

  /** Construct the sequence. */
  public A210759() {
    this(10000);
  }

  /**
   * Construct the sequence with an exclusive upper limit.
   * @param limit upper limit, a positive power of ten
   */
  protected A210759(final int limit) {
    mLimit = limit;
  }

  @Override
  public Z next() {
    if (mN < 0) {
      return null;
    }
    do {
      // Visit [1, limit) in preorder of its decimal-prefix tree.
      if (mN == 0) {
        mN = 1;
      } else if (mN <= (mLimit - 1) / 10) {
        mN *= 10;
      } else {
        while (mN % 10 == 9) {
          mN /= 10;
        }
        if (mN == 0) {
          mN = -1;
          return null;
        }
        ++mN;
      }
    } while (!mPrime.isPrime(mN));
    return Z.valueOf(mN);
  }
}
