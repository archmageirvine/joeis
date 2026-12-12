package irvine.oeis;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;

/**
 * Invariant factor or elementary divisor rows of the groups of units modulo a sequence of moduli.
 * @author Gregory Morse
 */
public class UnitFactorsRows extends AbstractSequence {

  private final Sequence mModuli;
  private final boolean mElementary;
  private Iterator<Z> mRow = Collections.emptyIterator();

  /**
   * Construct the flattened rows.
   * @param offset sequence offset
   * @param moduli positive moduli
   * @param elementary use elementary divisors rather than invariant factors
   */
  protected UnitFactorsRows(final int offset, final Sequence moduli, final boolean elementary) {
    super(offset);
    mModuli = moduli;
    mElementary = elementary;
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      final Z n = mModuli.next();
      final List<Z> row = mElementary ? UnitGroup.elementaryDivisors(n) : UnitGroup.invariantFactors(n);
      if (!mElementary) {
        Collections.reverse(row);
      }
      mRow = (row.isEmpty() ? List.of(Z.ONE) : row).iterator();
    }
    return mRow.next();
  }
}
