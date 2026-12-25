package irvine.oeis.a097;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.partition.PartSizePartitions;

/**
 * A097876 Number of ways to partition n into sums of squares of nonprimes.
 * @author Gregory Morse
 */
public class A097876 extends PartSizePartitions {
  /** Construct the sequence. */
  public A097876() {
    super(0, new Sequence1() {
      private final Fast mPrime = new Fast();
      private long mN = 0;

      @Override
      public Z next() {
        while (mPrime.isPrime(++mN)) {
          // Skip primes.
        }
        return Z.valueOf(mN).square();
      }
    });
  }
}
