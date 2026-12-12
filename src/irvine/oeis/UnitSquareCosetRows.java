package irvine.oeis;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.group.UnitSquareCosets;
import irvine.math.z.Z;

/**
 * Flatten the rows of the least representatives of unit square cosets.
 * @author Gregory Morse
 */
public class UnitSquareCosetRows extends AbstractSequence {

  private final Sequence mModuli;
  private Iterator<Z> mRow = Collections.emptyIterator();

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param moduli sequence of moduli defining consecutive rows
   */
  protected UnitSquareCosetRows(final int offset, final Sequence moduli) {
    super(offset);
    mModuli = moduli;
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = UnitSquareCosets.representatives(mModuli.next()).iterator();
    }
    return mRow.next();
  }
}
