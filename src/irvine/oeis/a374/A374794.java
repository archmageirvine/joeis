package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a121.A121692;

/**
 * A374794 Number of deco polyominoes of height 2n and vertical height n.
 * @author Gregory Morse
 */
public class A374794 extends Sequence0 {

  private final A121692 mHeights = new A121692();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mN == 0 ? Z.ONE : mHeights.a(2L * mN, mN);
  }
}
