package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A392745 The number of partitions of n into parts, so that there exists a part i with multiplicity i.
 * @author Gregory Morse
 */
public class A392745 extends Sequence0 {

  private Z[] mWithout = {Z.ONE};
  private int mN = -1;

  private void extend() {
    final int size = Math.multiplyExact(mWithout.length, 2);
    final Z[] without = new Z[size];
    for (int k = 0; k < size; ++k) {
      without[k] = Functions.PARTITIONS.z(k);
    }
    // Excluding exactly k copies of part k multiplies the partition g.f. by 1 - x^(k^2) + x^(k^2+k).
    for (int k = 1; (long) k * k < size; ++k) {
      final int square = k * k;
      for (int j = size - 1; j >= square; --j) {
        without[j] = without[j].subtract(without[j - square]);
        if (j - square >= k) {
          without[j] = without[j].add(without[j - square - k]);
        }
      }
    }
    mWithout = without;
  }

  @Override
  public Z next() {
    if (++mN == mWithout.length) {
      extend();
    }
    return Functions.PARTITIONS.z(mN).subtract(mWithout[mN]);
  }

  /** Construct the sequence. */
  public A392745() {
    super();
  }
}
