package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Inverse antidiagonal positions in the two dispersions of the evil numbers.
 * @author Gregory Morse
 */
public class EvilDispersionInverse extends Sequence1 {

  private final boolean mTranspose;
  private Z mN = Z.ZERO;

  /**
   * Construct the inverse.
   * @param transpose whether to exchange the ordinary row and column
   */
  protected EvilDispersionInverse(final boolean transpose) {
    mTranspose = transpose;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z row;
    final int col;
    if ((mN.bitCount() & 1) == 1) {
      // The mixed-parity pair (2*k,2*k+1) contains the (k+1)-st odious number.
      row = mN.divide2().add(1);
      col = 1;
    } else {
      // The second column is 2*odious+1; later columns double it.
      final int shift = mN.getLowestSetBit();
      row = mN.shiftRight(shift).shiftRight(2).add(1);
      col = shift + 2;
    }
    final Z diagonal = row.add(col - 2);
    return diagonal.multiply(diagonal.add(1)).divide2().add(mTranspose ? Z.valueOf(col) : row);
  }
}
