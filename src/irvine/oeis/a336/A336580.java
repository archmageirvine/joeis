package irvine.oeis.a336;

import java.util.Set;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A336580 Numbers k such that A334676(k) = 1.
 * @author Gregory Morse
 */
public class A336580 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>(Set.of(Z.ONE));

  @Override
  public Z next() {
    final Z n = mPending.pollFirst();
    // Reverse the division: n*d can return to n if it contains d.
    for (int d = 2; d <= 9; ++d) {
      final Z k = n.multiply(d);
      if ((Functions.SYNDROME.i(k) & (1 << d)) != 0) {
        mPending.add(k);
      }
    }
    return n;
  }
}
