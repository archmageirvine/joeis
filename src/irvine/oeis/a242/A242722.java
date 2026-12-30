package irvine.oeis.a242;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A242722 Lexicographically earliest sequence of distinct positive integers such that for any n&gt;0 the number of ones in the binary representation of a(n) divides n.
 * @author Gregory Morse
 */
public class A242722 extends Sequence1 {

  private final Map<Integer, Z> mNext = new HashMap<>();
  private int mN = 0;

  @Override
  public Z next() {
    Z best = mNext.getOrDefault(1, Z.ONE);
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      final int k = d.intValueExact();
      if (k <= best.bitLength()) {
        best = best.min(mNext.computeIfAbsent(k, j -> Z.ONE.shiftLeft(j).subtract(1)));
      }
    }
    mNext.put(best.bitCount(), Functions.SWIZZLE.z(best));
    return best;
  }
}
