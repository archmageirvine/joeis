package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000670;

/**
 * A163270 First column of the inverse of the entrywise product of the lower triangular matrices A047999 and A154990.
 * @author Gregory Morse
 */
public class A163270 extends Sequence1 {

  private final A000670 mFubini = new A000670();
  private int mN = 0;

  @Override
  public Z next() {
    // Strict chains of subsets correspond to ordered partitions of the set bits.
    return mFubini.a(Integer.bitCount(mN++));
  }
}
