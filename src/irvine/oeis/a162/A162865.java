package irvine.oeis.a162;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A162865 Initial prime of exactly nine consecutive primes congruent to 1 modulo 4.
 * @author Gregory Morse
 */
public class A162865 extends Sequence1 {

  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private final int mResidue;

  protected A162865(final int residue) {
    mResidue = residue;
  }

  /** Construct the sequence. */
  public A162865() {
    this(1);
  }

  @Override
  public Z next() {
    while (true) {
      final long p = mPrimes.nextPrime();
      if (p % 4 == mResidue) {
        int count = 1;
        while (mPrimes.nextPrime() % 4 == mResidue) {
          ++count;
        }
        if (count == 9) {
          return Z.valueOf(p);
        }
      }
    }
  }
}
