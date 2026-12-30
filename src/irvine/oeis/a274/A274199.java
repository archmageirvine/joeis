package irvine.oeis.a274;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A274199 Limiting reverse row of the array A274190.
 * @author Gregory Morse
 */
public class A274199 extends AbstractSequence {

  private final Sequence mTriangle;
  private int mD = -1;

  /** Construct the sequence. */
  public A274199() {
    this(0, new A274190());
  }

  /**
   * Construct the limiting reverse row.
   * @param offset first index
   * @param triangle source triangle
   */
  protected A274199(final int offset, final Sequence triangle) {
    super(offset);
    mTriangle = triangle;
  }

  @Override
  public Z next() {
    // At distance d from the right, the second summand vanishes beyond row 2d.
    // T(2d,d) is at zero-based position 2d(d+1).
    if (++mD > 0) {
      mTriangle.skip(4 * mD - 1);
    }
    return mTriangle.next();
  }
}
