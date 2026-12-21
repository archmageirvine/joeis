package irvine.oeis.a180;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A180566 Triangle read by rows: T(n,k) is the number of unordered pairs of nodes at distance k in the Fibonacci tree of order n (entries in row n are the coefficients of the corresponding Wiener polynomial).
 * @author Gregory Morse
 */
public class A180566 extends AbstractSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final boolean mNewRoot;
  private Polynomial<Z> mLeft;
  private Polynomial<Z> mRight = RING.one();
  private Polynomial<Z> mPrevious = RING.zero();
  private Polynomial<Z> mRow = RING.zero();
  private int mK = 0;

  protected A180566(final int offset, final boolean newRoot, final boolean emptyTree) {
    super(offset);
    mNewRoot = newRoot;
    mLeft = emptyTree ? RING.zero() : RING.one();
    if (!newRoot) {
      mRow = RING.x();
      mRight = RING.add(RING.one(), mRow);
    }
  }

  /** Construct the sequence. */
  public A180566() {
    this(2, true, false);
  }

  @Override
  public Z next() {
    if (++mK > mRow.degree()) {
      // Join the two level polynomials via a new root or a single edge.
      final Polynomial<Z> cross = RING.multiply(mLeft, mRight).shift(mNewRoot ? 2 : 1);
      final Polynomial<Z> levels = mNewRoot ? RING.add(mLeft, mRight).shift(1) : mLeft.shift(1);
      final Polynomial<Z> within = RING.add(mPrevious, mRow);
      mPrevious = mRow;
      mRow = RING.add(within, mNewRoot ? RING.add(cross, levels) : cross);
      mLeft = mRight;
      mRight = RING.add(mNewRoot ? RING.one() : mRight, levels);
      mK = 1;
    }
    return mRow.coeff(mK);
  }
}
