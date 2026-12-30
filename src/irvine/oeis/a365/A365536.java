package irvine.oeis.a365;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A365536 a(n) = n for n &lt;= 2. Thereafter a(n) is the least novel multiple of the greatest prior term which is coprime to a(n-1).
 * @author Gregory Morse
 */
public class A365536 extends LeastUnusedMultipleSequence {

  // Among terms with the same prime support only the greatest can ever be selected.
  private final Map<Z, Z> mLargest = new HashMap<>();
  private Z mRad = Z.TWO;

  /** Construct the sequence. */
  public A365536() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    if (mLargest.isEmpty()) {
      mLargest.put(Z.ONE, Z.ONE);
      mLargest.put(Z.TWO, Z.TWO);
    }
    Z best = Z.ONE;
    Z rad = Z.ONE;
    for (final Map.Entry<Z, Z> e : mLargest.entrySet()) {
      if (e.getValue().compareTo(best) > 0 && e.getKey().gcd(mRad).isOne()) {
        best = e.getValue();
        rad = e.getKey();
      }
    }
    final Z t = multiple(best);
    mRad = rad.lcm(Functions.RAD.z(t.divide(best)));
    mLargest.merge(mRad, t, Z::max);
    return t;
  }
}
