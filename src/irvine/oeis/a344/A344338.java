package irvine.oeis.a344;

import java.util.ArrayList;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A344338 Smallest number that is the sum of two or more consecutive positive n-th powers in more than one way.
 * @author Georg Fischer, Gregory Morse
 */
public class A344338 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final ArrayList<Z> powers = new ArrayList<>();
    final TreeSet<Z> sums = new TreeSet<>();
    Z best = null;
    while (true) {
      final Z power = Z.valueOf(powers.size() + 1L).pow(mN);
      if (best != null && power.compareTo(best) >= 0) {
        return best;
      }
      sums.headSet(power).clear();
      Z sum = power;
      for (int k = powers.size() - 1; k >= 0; --k) {
        sum = sum.add(powers.get(k));
        if (best != null && sum.compareTo(best) >= 0) {
          break;
        }
        if (!sums.add(sum)) {
          best = sum;
          break;
        }
      }
      powers.add(power);
    }
  }
}
