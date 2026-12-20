package irvine.oeis.a032;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002262;

/**
 * A032531 An inventory sequence: triangle read by rows, where T(n, k), 0 &lt;= k &lt;= n, records the number of k's thus far in the flattened sequence.
 * @author Sean A. Irvine
 */
public class A032531 extends Sequence0 {

  private final Sequence mA002262 = new A002262();
  private final Map<Z, Z> mCounts = new HashMap<>();

  @Override
  public Z next() {
    final Z count = mCounts.getOrDefault(mA002262.next(), Z.ZERO);
    mCounts.merge(count, Z.ONE, Z::add);
    return count;
  }
}
