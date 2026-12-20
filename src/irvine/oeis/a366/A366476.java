package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a048.A048987;

/**
 * A366476 Number of possible chmess games at the end of the n-th ply.
 * @author Georg Fischer
 */
public class A366476 extends Sequence0 {

  // On each side's first move the back rank and pawn rank are occupied.
  // The king can also jump to any of the five squares within two files
  // on the third rank. None of these moves affects the opponent's opening.
  private static final int RADIUS = 2;
  private final Z mChoices = new A048987().skip().next().add(2 * RADIUS + 1);
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN > 2) {
      throw new UnsupportedOperationException("Subsequent plies require chmess move generation");
    }
    return mChoices.pow(mN);
  }
}
