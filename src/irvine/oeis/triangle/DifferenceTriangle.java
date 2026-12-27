package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Triangle of successive backward differences of a sequence.
 * @author Gregory Morse
 */
public class DifferenceTriangle extends Triangle {

  private final Sequence mSeq;

  /**
   * Construct the triangle.
   * @param offset first index
   * @param seq sequence forming the first column
   */
  public DifferenceTriangle(final int offset, final Sequence seq) {
    super(offset);
    mSeq = seq;
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? mSeq.next() : get(n, k - 1).subtract(get(n - 1, k - 1));
  }
}
