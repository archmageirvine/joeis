package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a097.A097591;

/**
 * A308962 Number of permutations of [4n] with exactly 2n increasing runs of odd length.
 * @author Gregory Morse
 */
public class A308962 extends Sequence0 {

  private final A097591 mCounts = new A097591();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.triangleElement(4 * mN, 2 * mN);
  }
}
