package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.RectangularDominoTilings;

/**
 * A340532 Number of domino tilings of a 16 X n rectangle.
 * @author Gregory Morse
 */
public class A340532 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return RectangularDominoTilings.count(16, n);
  }
}
