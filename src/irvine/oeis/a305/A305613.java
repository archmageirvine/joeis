package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A305613 Numbers whose multiset of prime factors is not knapsack.
 * @author Gregory Morse
 */
public class A305613 extends Sequence1 {

  private final A305611 mSums = new A305611();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      if (mSums.next().add(1).compareTo(Functions.SIGMA0.z(++mN)) < 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
