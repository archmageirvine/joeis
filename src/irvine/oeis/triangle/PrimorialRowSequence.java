package irvine.oeis.triangle;

import java.util.function.BiFunction;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Irregular rows indexed by the residues modulo successive primorials.
 * @author Gregory Morse
 */
public class PrimorialRowSequence extends Sequence0 {

  private final Fast mPrime = new Fast();
  private final BiFunction<Integer, Z, Z> mValue;
  private Z mP = Z.ONE;
  private Z mSize = Z.ONE;
  private Z mColumn = Z.ZERO;
  private int mRow = 0;

  /**
   * Construct the rows, beginning with row and column zero.
   * @param value function of the row and residue
   */
  protected PrimorialRowSequence(final BiFunction<Integer, Z, Z> value) {
    mValue = value;
  }

  @Override
  public Z next() {
    final Z result = mValue.apply(mRow, mColumn);
    mColumn = mColumn.add(1);
    if (mColumn.equals(mSize)) {
      mColumn = Z.ZERO;
      ++mRow;
      mP = mPrime.nextPrime(mP);
      mSize = mSize.multiply(mP);
    }
    return result;
  }
}
