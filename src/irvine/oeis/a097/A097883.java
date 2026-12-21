package irvine.oeis.a097;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A097883 Triangle read by rows where T(0,0) is 1, T(m,n) = smallest as-yet-unused (reading rows from left to right) positive integer which is coprime to both T(m-1,n) and T(m-1,n-1) (or is coprime to T(m-1,0) if n=0, or to T(m-1,m-1) if n=m).
 * @author Gregory Morse
 */
public class A097883 extends Triangle {

  private final BitSet mUsed = new BitSet();

  @Override
  protected Z compute(final int n, final int k) {
    final int left = k == 0 ? 1 : get(n - 1, k - 1).intValueExact();
    final int right = k == n ? 1 : get(n - 1, k).intValueExact();
    int v = mUsed.nextClearBit(1);
    while (Functions.GCD.i(left, v) != 1 || Functions.GCD.i(right, v) != 1) {
      v = mUsed.nextClearBit(v + 1);
    }
    mUsed.set(v);
    return Z.valueOf(v);
  }
}
