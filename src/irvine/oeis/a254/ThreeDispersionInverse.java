package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Inverse antidiagonal positions in the two dispersions of 3*n-1.
 * @author Gregory Morse
 */
public class ThreeDispersionInverse extends Sequence1 {

  private final boolean mTranspose;
  private Z mN = Z.ZERO;

  /**
   * Construct the inverse.
   * @param transpose whether the ordinary row and column should be swapped
   */
  protected ThreeDispersionInverse(final boolean transpose) {
    mTranspose = transpose;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    // In A254051, 2*a-1 = 3^(row-1)*(2*floor(3*column/2)-1).
    Z odd = mN.multiply2().subtract(1);
    long row = 1;
    while (odd.mod(3) == 0) {
      odd = odd.divide(3);
      ++row;
    }
    final Z col = odd.add(2).divide(3);
    final Z diagonal = col.add(row - 2);
    return diagonal.multiply(diagonal.add(1)).divide2().add(mTranspose ? col : Z.valueOf(row));
  }
}
