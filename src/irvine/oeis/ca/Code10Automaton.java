package irvine.oeis.ca;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Rows of the radius-two totalistic Code 10 automaton from a single live cell.
 * @author Gregory Morse
 */
public abstract class Code10Automaton extends Sequence0 {
  private Z mRow = Z.ONE;
  private int mGeneration;

  /**
   * Return the current row, with the rightmost cell in the least significant bit.
   * @return row
   */
  protected Z row() {
    return mRow;
  }

  /**
   * Return the generation of the current row.
   * @return generation
   */
  protected int generation() {
    return mGeneration;
  }

  /** Advance the automaton one generation. */
  protected void step() {
    final Z b = mRow.shiftLeft(1);
    final Z c = mRow.shiftLeft(2);
    final Z d = mRow.shiftLeft(3);
    final Z e = mRow.shiftLeft(4);
    // Code 10 accepts odd populations except when all five cells are live.
    mRow = mRow.xor(b).xor(c).xor(d).xor(e).xor(mRow.and(b).and(c).and(d).and(e));
    ++mGeneration;
  }
}
