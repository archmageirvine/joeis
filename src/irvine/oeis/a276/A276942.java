package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.triangle.Triangle;

/**
 * A276942 Square array A(row,col): A(row,1) = A276937(row), and for col &gt; 1, A(row,col) = A003961(A(row,col-1)), read by descending antidiagonals: A(1,1), A(1,2), A(2,1), A(1,3), A(2,2), A(3,1), etc.
 * @author Gregory Morse
 */
public class A276942 extends Triangle {

  private final Sequence mSeeds = new A276937();
  private final DirectSequence mShift = new A003961();

  /** Construct the sequence. */
  public A276942() {
    super(2);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == n ? mSeeds.next() : mShift.a(get(n - 1, k));
  }
}
