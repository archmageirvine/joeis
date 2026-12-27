package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A175038 In the sequence of positive integers A000027, number of digits between successive primes.
 * @author Gregory Morse
 */
public class A175038 extends ConsecutiveSequence {

  @Override
  public Z next() {
    final Z p = super.next();
    final Z q = mTerms[(mCix + 1) & mMask];
    long count = 0;
    for (Z k = p.add(1); k.compareTo(q) < 0; k = k.add(1)) {
      count += k.toString().length();
    }
    return Z.valueOf(count);
  }
}
