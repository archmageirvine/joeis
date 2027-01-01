package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a153.A153490;

/**
 * A292688 Antidiagonals of the Sierpinski carpet (as binary numbers).
 * @author Gregory Morse
 */
public class A292688 extends Sequence1 {

  private final A153490 mCarpet = new A153490();
  private int mN = 0;

  @Override
  public Z next() {
    final StringBuilder sb = new StringBuilder(++mN);
    for (int k = 0; k < mN; ++k) {
      sb.append(mCarpet.next());
    }
    return new Z(sb.toString());
  }
}
