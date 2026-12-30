package irvine.oeis.a383;

import java.util.HashMap;
import java.util.Map;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A383970 Inventory sequence: record the number of prior terms such that if 2 then 4, then 6,... are added the result is a prime. Reset the count at each term = 0.
 * @author Gregory Morse
 */
public class A383970 extends Sequence1 {

  private final HashMap<Integer, Integer> mCounts = new HashMap<>();
  private long mAdd = 2;

  @Override
  public Z next() {
    int t = 0;
    for (final Map.Entry<Integer, Integer> e : mCounts.entrySet()) {
      if (Predicates.PRIME.is(e.getKey() + mAdd)) {
        t += e.getValue();
      }
    }
    mCounts.merge(t, 1, Integer::sum);
    mAdd = t == 0 ? 2 : mAdd + 2;
    return Z.valueOf(t);
  }
}
