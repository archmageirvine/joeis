package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A375912 Primes p such that p*nextprime(p)+1 and p + nextprime(p)+1 are both perfect squares where nextprime(p) is the smallest prime that is larger than p.
 * @author Gregory Morse
 */
public class A375912 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A375912() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.add(q).add(1).isSquare() && p.multiply(q).add(1).isSquare();
  }
}
