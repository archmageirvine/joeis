package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Positions of a given symbol in the iterated run-length appending word.
 * @author Gregory Morse
 */
public class RunAppendPosition extends Sequence1 {

  private final RunAppendWord mWord = new RunAppendWord();
  private final Z mSymbol;
  private Z mN = Z.ZERO;

  /**
   * Construct the sequence.
   * @param symbol symbol to find
   */
  protected RunAppendPosition(final int symbol) {
    mSymbol = Z.valueOf(symbol);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return mWord.position(mSymbol, mN);
  }
}
