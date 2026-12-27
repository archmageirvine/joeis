package irvine.oeis.a365;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a119.A119993;

/**
 * A365234 Primes not in A119993.
 * @author Gregory Morse
 */
public class A365234 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A119993 mA = new A119993();
  private final Set<Z> mSeen = new HashSet<>();

  @Override
  public Z next() {
    // A119993(n) >= prime(n), but its values need not be increasing.
    while (true) {
      final Z p = mPrimes.next();
      mSeen.add(mA.next());
      if (!mSeen.remove(p)) {
        return p;
      }
    }
  }
}
