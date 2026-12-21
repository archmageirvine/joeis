package irvine.oeis.a292;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.OddResidueOrbit;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A292266 Restricted growth sequence transform of A292265; a filter related to Shevelev's algorithm for computing A002326.
 * @author Gregory Morse
 */
public class A292266 extends Sequence0 {

  private final Map<List<Long>, Z> mLabels = new HashMap<>();
  private long mN = -1;

  @Override
  public Z next() {
    // A019565(k) includes prime(j+1) precisely when bit j of k is set.
    // Label the six prime exponents of A292265 instead of forming the product.
    final OddResidueOrbit orbit = new OddResidueOrbit(++mN);
    final long[] counts = new long[6];
    do {
      int k = orbit.advance();
      while (k != 0) {
        ++counts[Integer.numberOfTrailingZeros(k)];
        k &= k - 1;
      }
    } while (orbit.value() != 1);
    final List<Long> key = List.of(counts[0], counts[1], counts[2], counts[3], counts[4], counts[5]);
    return mLabels.computeIfAbsent(key, k -> Z.valueOf(mLabels.size() + 1));
  }
}
