package irvine.oeis.a374;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A374695 a(1) = 2; a(n) is the second smallest multiple of n different from a(1), ..., a(n-1).
 * @author Gregory Morse
 */
public class A374695 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    Z m = Z.valueOf(++mN);
    while (mUsed.contains(m)) {
      m = m.add(mN);
    }
    do {
      m = m.add(mN);
    } while (!mUsed.add(m));
    return m;
  }
}
