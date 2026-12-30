package irvine.oeis.a138;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A138753 Number of iterations of A138754 before reaching a number for the second time, when starting with n.
 * @author Gregory Morse
 */
public class A138753 extends Sequence1 {

  private final Fast mNext = new Fast();
  private final A000040 mPrimes = new A000040();

  @Override
  public Z next() {
    // Work on the primes themselves: prime indexing preserves repeats.
    final Set<Z> seen = new HashSet<>();
    Z p = mPrimes.next();
    while (seen.add(p)) {
      p = mNext.nextPrime(p.mod(3) == 2 ? p.divide2() : p.multiply2());
    }
    return Z.valueOf(seen.size());
  }
}
