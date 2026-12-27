package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a267.A267124;
import irvine.oeis.memory.MemorySequence;

/**
 * A374030 Number of decompositions of 2n-1 into sums of a prime and a primitive practical number (A267124).
 * @author Gregory Morse
 */
public class A374030 extends Sequence1 {

  private final MemorySequence mPractical = MemorySequence.cachedSequence(new A267124());
  private long mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN).multiply2().subtract(1);
    long count = 0;
    for (int k = 0; ; ++k) {
      final Z p = n.subtract(mPractical.a(k));
      if (p.compareTo(2) < 0) {
        return Z.valueOf(count);
      }
      if (p.isProbablePrime()) {
        ++count;
      }
    }
  }
}
