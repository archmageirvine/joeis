package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * A038385 Number of perifusenes with one internal vertex.
 * @author Gregory Morse
 */
public class A038385 extends A038380 {

  private final Sequence mUnbranched = new A038383();
  private int mN = -1;

  @Override
  public Z next() {
    final Z branched = super.next().subtract(mUnbranched.next());
    // Exclude the bare three-hexagon core.
    return ++mN == 3 ? Z.ZERO : branched;
  }
}
