package irvine.oeis.a383;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.Sequence1;
import irvine.oeis.a382.A382877;

/**
 * A383015 Numbers whose prime indices have more than one permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383015 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mLimit = Z.ONE;

  private void extend(final Z n, final Z[] indices, final int start) {
    for (int j = start; j < indices.length; ++j) {
      final Z p = Functions.PRIME.z(indices[j]);
      for (Z m = n.multiply(p); m.compareTo(mLimit) <= 0; m = m.multiply(p)) {
        if (m.multiply2().compareTo(mLimit) > 0 && A382877.count(CompositionParts.primeIndices(m)).compareTo(Z.ONE) > 0) {
          mPending.add(m);
        }
        extend(m, indices, j + 1);
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      mLimit = mLimit.multiply2();
      // At least two distinct primes occur. If the least prime has
      // index i and exponent e, every larger index divides i*e.
      for (int i = 1; ; ++i) {
        final Z p = Functions.PRIME.z(i);
        if (p.square().compareTo(mLimit) > 0) {
          break;
        }
        int e = 2;
        for (Z power = p.square(); power.multiply(p).compareTo(mLimit) <= 0; power = power.multiply(p), ++e) {
          final Z[] indices = Jaguar.factor((long) i * e).divisorsSorted();
          int start = 0;
          while (start < indices.length && indices[start].compareTo(Z.valueOf(i)) <= 0) {
            ++start;
          }
          extend(power, indices, start);
        }
      }
    }
    return mPending.pollFirst();
  }
}
