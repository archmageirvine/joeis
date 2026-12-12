package irvine.oeis.a254;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.A005187;

/**
 * A254106 Inverse permutation to A254105.
 * @author Gregory Morse
 */
public class A254106 extends CachedSequence {

  /** Construct the sequence. */
  public A254106() {
    this(false);
  }

  private final A005187 mFirstColumn = new A005187();
  private final boolean mTranspose;

  /**
   * Recover the position in either of the transposed dispersions.
   * @param transpose whether to exchange the two coordinates
   */
  protected A254106(final boolean transpose) {
    super(1);
    mTranspose = transpose;
  }

  @Override
  protected Z compute(Z n) {
    Z column = Z.ONE;
    while (true) {
      Z lo = n.divide2();
      Z hi = n.add(1);
      while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
        final Z mid = lo.add(hi).divide2();
        if (mFirstColumn.a(mid).compareTo(n) <= 0) {
          lo = mid;
        } else {
          hi = mid;
        }
      }
      if (mFirstColumn.a(lo).equals(n)) {
        final Z diagonal = lo.add(column).subtract(1);
        return diagonal.multiply(diagonal.subtract(1)).divide2().add(mTranspose ? column : lo);
      }
      // The rank of n in the positive complement is n minus the
      // number of positive first-column entries not exceeding n.
      n = n.subtract(lo);
      column = column.add(1);
    }
  }
}
