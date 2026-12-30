package irvine.oeis.a095;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * A095955 Function f(x) = phi(sigma(x)) is iterated with initial value n; a(n) is the length of the cycle into which the trajectory merges.
 * @author Gregory Morse
 */
public class A095955 extends Sequence1 {

  private final DynamicIntArray mLengths = new DynamicIntArray();
  private long mN = 0;

  @Override
  public Z next() {
    Z x = Z.valueOf(++mN);
    final Map<Z, Integer> path = new HashMap<>();
    int length;
    while (true) {
      // Only cache small arguments: an excursion can be much larger than its start.
      length = x.bitLength() <= 22 ? mLengths.get(x.intValue()) : 0;
      if (length != 0) {
        break;
      }
      final Integer first = path.putIfAbsent(x, path.size());
      if (first != null) {
        length = path.size() - first;
        break;
      }
      x = Functions.PHI.z(Functions.SIGMA1.z(x));
    }
    for (final Z y : path.keySet()) {
      if (y.bitLength() <= 22) {
        mLengths.set(y.intValue(), length);
      }
    }
    return Z.valueOf(length);
  }
}
