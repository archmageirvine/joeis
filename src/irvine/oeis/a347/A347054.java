package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.RectangularDominoTilings;

/**
 * A347054 Number of domino tilings of a 32 X n rectangle.
 * @author Gregory Morse
 */
public class A347054 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return RectangularDominoTilings.count(32, n);
  }
}
