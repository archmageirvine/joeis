package irvine.oeis.a225;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001248;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A225809 Primes p such that p+q+1 is the square of a prime, where q is the next prime after p.
 * @author Gregory Morse
 */
public class A225809 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Sequence mSums;

  /** Construct the sequence. */
  public A225809() {
    this(new SimpleTransformSequence(1, new A001248(), v -> v.subtract(1)));
  }

  /**
   * Lesser of consecutive primes with the given sums.
   * @param sums increasing sequence of candidate sums
   */
  protected A225809(final Sequence sums) {
    mSums = sums;
  }

  @Override
  public Z next() {
    while (true) {
      final Z sum = mSums.next();
      if (sum.compareTo(Z.FIVE) >= 0) {
        final Z p = mPrime.prevPrime(sum.add(1).divide2());
        if (p.add(mPrime.nextPrime(p)).equals(sum)) {
          return p;
        }
      }
    }
  }
}
