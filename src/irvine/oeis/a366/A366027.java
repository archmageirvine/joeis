package irvine.oeis.a366;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A366027 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, if 2^(d-1) appears in the binary expansion of a(n) then d divides n.
 * @author Gregory Morse
 */
public class A366027 extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z mask = Z.ZERO;
    for (int d = 1; d <= mN / d; ++d) {
      if (mN % d == 0) {
        mask = mask.setBit(d - 1).setBit(mN / d - 1);
      }
    }
    // Enumerate the nonempty submasks in increasing order.
    Z k = Z.ZERO;
    do {
      k = k.subtract(mask).and(mask);
    } while (!mUsed.add(k));
    return k;
  }
}
