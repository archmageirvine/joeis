package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A236103 Number of distinct partition numbers dividing n.
 * @author Gregory Morse
 */
public class A236103 extends Sequence1 {

  private int mN;

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    for (int k = 1; ; ++k) {
      final Z p = Functions.PARTITIONS.z(k);
      if (p.compareTo(mN) > 0) {
        return Z.valueOf(count);
      }
      if (mN % p.intValueExact() == 0) {
        ++count;
      }
    }
  }
}
