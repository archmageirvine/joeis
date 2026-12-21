package irvine.oeis.a111;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.triangle.Triangle;

/**
 * A111540 Matrix inverse of triangle A111536.
 * @author Gregory Morse
 */
public class A111540 extends Triangle {

  private final DirectSequence mColumn;

  /**
   * Construct the inverse.
   * @param column unsigned subdiagonals beyond the first, starting at index 1
   */
  protected A111540(final Sequence column) {
    super(0);
    mColumn = DirectSequence.create(column);
  }

  /** Construct the sequence. */
  public A111540() {
    this(new A111537());
  }

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : n == k + 1 ? Z.valueOf(-n) : mColumn.a(n - k - 1).negate();
  }
}
