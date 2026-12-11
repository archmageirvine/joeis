package irvine.oeis.a352;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;

/**
 * A352699 Highly composite numbers that cease to be highly composite if divided by their largest prime factor.
 * @author Gregory Morse
 */
public class A352699 extends StreamingHighlyCompositeNumbers {
  private final Set<Z> mEarlier = new HashSet<>();

  @Override
  public Z next() {
    while (true) {
      final Z n = super.next();
      mEarlier.add(n);
      if (!mEarlier.contains(n.divide(largestPrime()))) {
        return n;
      }
    }
  }
}
