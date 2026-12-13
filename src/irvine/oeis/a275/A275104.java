package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000695;
import irvine.oeis.a163.A163355;

/**
 * A275104 First row of Hilbert curve in A275103.
 * @author Gregory Morse
 */
public class A275104 extends Sequence0 {

  private static final DirectSequence SPREAD = new A000695();
  private static final DirectSequence HILBERT = new A163355();
  private final DirectSequence mGrid = DirectSequence.create(new A275103());
  private final boolean mColumn;
  private long mN = -1;

  /** Construct the sequence. */
  public A275104() {
    this(false);
  }

  /**
   * Select a coordinate axis.
   * @param column whether to return the column rather than the row
   */
  protected A275104(final boolean column) {
    mColumn = column;
  }

  @Override
  public Z next() {
    final Z coordinate = SPREAD.a(++mN);
    return mGrid.a(HILBERT.a(mColumn ? coordinate : coordinate.multiply2()));
  }
}
