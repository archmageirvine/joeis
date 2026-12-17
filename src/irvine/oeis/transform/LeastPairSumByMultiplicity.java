package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence;

/**
 * Least sum of two positive terms with exactly n unordered representations, allowing equal terms.
 * @author Gregory Morse
 */
public class LeastPairSumByMultiplicity extends FiniteSequence {

  private static Z[] terms(final Sequence seq, final int count) {
    final Z[] res = new Z[count];
    final List<Z> values = new ArrayList<>();
    final TreeMap<Z, Integer> sums = new TreeMap<>();
    int remaining = count;
    while (remaining > 0) {
      final Z v = seq.next();
      if (v.isZero()) {
        continue;
      }
      // Sums below v plus the smallest positive term now have their final multiplicities.
      final Z limit = values.isEmpty() ? v : v.add(values.get(0));
      while (!sums.isEmpty() && sums.firstKey().compareTo(limit) < 0) {
        final Map.Entry<Z, Integer> e = sums.pollFirstEntry();
        final int k = e.getValue() - 1;
        if (k < count && res[k] == null) {
          res[k] = e.getKey();
          --remaining;
        }
      }
      values.add(v);
      for (final Z u : values) {
        sums.merge(u.add(v), 1, Integer::sum);
      }
    }
    return res;
  }

  /**
   * Construct the known prefix. The search cannot certify nonexistence of a representation count.
   * @param seq strictly increasing nonnegative sequence
   * @param count number of known attainable multiplicities starting at 1
   */
  protected LeastPairSumByMultiplicity(final Sequence seq, final int count) {
    super(1, BRIEF, terms(seq, count));
  }
}
