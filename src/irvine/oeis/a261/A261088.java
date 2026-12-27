package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A261088 Number of steps needed to reach zero when starting from k = n^2 and repeatedly applying the map that replaces k with k - d(k), where d(k) is the number of divisors of k (A000005).
 * @author Gregory Morse
 */
public class A261088 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return Z.valueOf(mTree.depth(Math.multiplyExact(mN, mN)));
  }
}
