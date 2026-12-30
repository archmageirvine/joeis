package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A265346 Inverse permutation to A265345.
 * @author Gregory Morse
 */
public class A265346 extends LambdaSequence {

  /** Construct the sequence. */
  public A265346() {
    super(1, n -> rank(A265910.reverse(n), false));
  }

  static Z rank(final Z x, final boolean transpose) {
    final Z row = Z.valueOf(x.getLowestSetBit());
    final Z col = A265910.column(x);
    return Functions.TRIANGULAR.z(row.add(col)).add(transpose ? col : row).add(1);
  }
}
