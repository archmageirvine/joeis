package irvine.oeis.gf;

import irvine.math.z.Z;

/**
 * An integer series with linear coefficient one whose repeated composition has coefficients in 1..k,
 * or the corresponding composed series.
 * @author Gregory Morse
 */
public class CompositionResidues extends CompositionEquation {

  private final int mOrder;
  private final boolean mComposed;

  protected CompositionResidues(final int order, final boolean composed) {
    super(1, 1, 1, order, false, 1);
    mOrder = order;
    mComposed = composed;
  }

  @Override
  protected Z determine(final int n) {
    final Z lower = coefficient(mOrder, n);
    final long remainder = lower.subtract(1).divideAndRemainder(mOrder)[1].longValueExact();
    final long chosen = Math.floorMod(remainder, mOrder) + 1L;
    return Z.valueOf(chosen).subtract(lower).divide(mOrder);
  }

  @Override
  protected Z output(final int n) {
    return coefficient(mComposed ? mOrder : 1, n);
  }
}
