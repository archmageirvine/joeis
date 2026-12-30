package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A094275 Triangle read by rows: for 1 &lt;= k &lt; n, a(n, k) is the least number not already used. For n &gt; 1, a(n, n) is the least number not already used such that the product of the n-th row is a multiple of the product of the previous row.
 * @author Gregory Morse
 */
public class A094275 extends LeastUnusedMultipleSequence {

  private Z mPrevious = Z.ONE;
  private Z mProduct = Z.ONE;
  private int mRow = 2;
  private int mCol = 1;

  /** Construct the sequence. */
  public A094275() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final Z t = multiple(mCol == mRow ? mPrevious.divide(mPrevious.gcd(mProduct)) : Z.ONE);
    mProduct = mProduct.multiply(t);
    if (++mCol > mRow) {
      mPrevious = mProduct;
      mProduct = Z.ONE;
      ++mRow;
      mCol = 1;
    }
    return t;
  }
}
