package irvine.oeis.a246;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a242.A242095;

/**
 * A246149 Number of inequivalent n X 4 binary matrices, where equivalence means permutations of rows or columns or the symbol set.
 * @author Gregory Morse
 */
public class A246149 extends Sequence0 {

  private final int mColumns;
  private int mN = -1;

  protected A246149(final int columns) {
    mColumns = columns;
  }

  /** Construct the sequence. */
  public A246149() {
    this(4);
  }

  @Override
  public Z next() {
    return A242095.count(++mN, mColumns, 2);
  }
}
