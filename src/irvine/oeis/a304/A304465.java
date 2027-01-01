package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A304465 If n is prime, set a(n) = 1. Otherwise, start with the multiset of prime factors of n, and given a multiset take the multiset of its multiplicities. Repeating this until a multiset of size 1 is reached, set a(n) to the unique element of this multiset.
 * @author Gregory Morse
 */
public class A304465 extends Sequence1 {

  private final A304464 mValues = new A304464();
  private long mN = 0;

  @Override
  public Z next() {
    final Z term = mValues.next();
    return Z.valueOf(++mN).isProbablePrime() ? Z.ONE : term;
  }
}
