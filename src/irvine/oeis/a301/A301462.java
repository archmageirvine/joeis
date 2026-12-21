package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A301462 Number of enriched r-trees of size n.
 * @author Gregory Morse
 */
public class A301462 extends AbstractSequence {

  private final EnrichedPTrees.Forests mForests = new EnrichedPTrees.Forests();
  private int mN;
  private Z mLast;

  /** Construct the sequence. */
  public A301462() {
    this(0);
  }

  /** Construct with the given offset. */
  protected A301462(final int offset) {
    super(offset);
    mN = offset - 1;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN == 1) {
      mLast = getOffset() == 0 ? Z.TWO : Z.ONE;
    } else {
      mLast = mForests.next(mLast).add(mLast).add(1);
    }
    return mLast;
  }
}
