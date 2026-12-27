package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.triangle.PowerColumnRecurrenceTriangle;

/**
 * A136231 Triangle W, read by rows, where column k of W = column 0 of W^(k+1) for k&gt;=0 such that W equals the matrix cube of P = A136220 with column 0 of W = column 0 of P shift up one row.
 * @author Gregory Morse
 */
public class A136231 extends PowerColumnRecurrenceTriangle {

  // W(n, 0) = P(n + 1, 0); the superclass supplies W(0, 0).
  private final Sequence mColumn = new A136221().skip(2);

  @Override
  protected Z leadingTerm(final int n, final Z[] row) {
    return mColumn.next();
  }
}
