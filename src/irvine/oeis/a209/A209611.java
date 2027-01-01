package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A209611 Primes prime(k) such that prime(k)*(prime(k+1)-prime(k)) &lt;= 2^(prime(k+1)-prime(k)).
 * @author Gregory Morse
 */
public class A209611 extends ConsecutiveSequence {

  /** Construct the sequence. */
  public A209611() {
    super(1, 1, 8);
  }

  @Override
  protected boolean condition() {
    final Z p = mTerms[mCix];
    final Z q = mTerms[(mCix + 1) & mMask];
    final Z gap = q.subtract(p);
    return p.multiply(gap).compareTo(Z.ONE.shiftLeft(gap.longValueExact())) <= 0;
  }
}
