package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.RectangularDominoTilings;

/**
 * A340535 Number of domino tilings (or dimer coverings) of the 2n X n grid.
 * @author Gregory Morse
 */
public class A340535 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return RectangularDominoTilings.count(n, 2 * n);
  }
}
