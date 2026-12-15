package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.GridHomomorphisms;

/**
 * A223196
 * @author Gregory Morse
 */
public class A223196 extends GridHomomorphisms {

  private final boolean mSquare;
  private int mN;
  private int mK;

  /**
   * Construct the sequence.
   * @param square true for squares, false for the antidiagonal array
   */
  protected A223196(final boolean square) {
    super(GraphFactory.complete(3), square ? 0 : -1);
    mSquare = square;
  }

  /** Construct the sequence. */
  public A223196() {
    this(true);
  }

  @Override
  public Z next() {
    if (mSquare) {
      mK = ++mN;
    } else if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    // Color by opposite face pairs, then choose either face except at the fixed corner.
    final long cells = (long) mK * (mSquare ? mN : mN + 1 - mK);
    return super.next().divide(3).shiftLeft(cells - 1);
  }
}
