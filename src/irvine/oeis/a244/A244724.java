package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.recur.MexSequence;

/**
 * A244724 Lexicographically earliest permutation of the natural numbers such that primes and composites alternate in the sums of adjacent terms.
 * @author Gregory Morse
 */
public class A244724 extends Sequence1 {

  private final MexSequence mSeq = new MexSequence(1, (s, n) -> s.mex(k -> s.previous().add(k).isProbablePrime() == ((n & 1) == 0)), "1");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
