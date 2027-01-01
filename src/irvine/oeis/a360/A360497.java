package irvine.oeis.a360;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A360497 Maximal sequence of primes whose digits are primes and whose digit sum is also a term.
 * @author Gregory Morse
 */
public class A360497 extends A000040 {

  private final Set<Z> mSeen = new HashSet<>();

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      if (p.toString().matches("[2357]+") && (p.compareTo(Z.TEN) < 0 || mSeen.contains(Functions.DIGIT_SUM.z(p)))) {
        mSeen.add(p);
        return p;
      }
    }
  }
}
