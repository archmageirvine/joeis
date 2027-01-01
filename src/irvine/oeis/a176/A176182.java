package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A176182 Primes p(n) such that gcd(p(n)-1, p(n+1)-1) &lt; gcd(p(n)+1, p(n+1)+1).
 * @author Gregory Morse
 */
public class A176182 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A176182() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    return p.subtract(1).gcd(q.subtract(1)).compareTo(p.add(1).gcd(q.add(1))) < 0;
  }
}
