package irvine.oeis.a160;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A160256 a(1)=1, a(2)=2. For n &gt;=3, a(n) = the smallest positive integer not occurring earlier in the sequence such that a(n)*a(n-1)/a(n-2) is an integer.
 * @author Gregory Morse
 */
public class A160256 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private final Map<Z, Z> mNext = new HashMap<>();
  private Z mOlder = Z.ONE;
  private Z mLast = Z.ONE;

  @Override
  public Z next() {
    final Z step = mOlder.divide(mOlder.gcd(mLast));
    Z t = mNext.getOrDefault(step, step);
    while (!mUsed.add(t)) {
      t = t.add(step);
    }
    mNext.put(step, t.add(step));
    mOlder = mLast;
    mLast = t;
    return t;
  }
}
