package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a359.A359804;

/**
 * A361722 Index of where prime(n) first appears as a divisor of any term in A359804.
 * @author Gregory Morse
 */
public class A361722 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final DirectSequence mSource = DirectSequence.create(new A359804());

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    // If p never divides a term, only the finitely many primes through p
    // can be selected. Repeatedly selecting one exhausts its multiples,
    // including its product with p.
    long k = 0;
    while (!mSource.a(++k).mod(p).isZero()) {
      // Keep searching.
    }
    return Z.valueOf(k);
  }
}
