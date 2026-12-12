package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a004.A004001;

/**
 * A267102 Inverse permutation to A265901.
 * @author Gregory Morse
 */
public class A267102 extends CachedSequence {

  /** Construct the sequence. */
  public A267102() {
    this(false);
  }

  private final A004001 mConway = new A004001();
  private final boolean mTranspose;

  /**
   * Recover the position in either of the transposed Conway arrays.
   * @param transpose whether to exchange the row and column
   */
  protected A267102(final boolean transpose) {
    super(1);
    mTranspose = transpose;
  }

  @Override
  protected Z compute(Z n) {
    Z column = Z.ONE;
    Z row = mConway.a(n);
    // Noninitial entries are repeated Conway values. Undo one application
    // of A087686(1 + x) by taking the repeated value's rank minus one.
    while (!n.isOne() && row.equals(mConway.a(n.subtract(1)))) {
      n = n.subtract(row);
      column = column.add(1);
      row = mConway.a(n);
    }
    final Z diagonal = row.add(column).subtract(1);
    return diagonal.multiply(diagonal.subtract(1)).divide2().add(mTranspose ? column : row);
  }
}
